package com.agrofores.paltform.common.exception;

import com.agrofores.paltform.common.exception.model.ApiErrorResponse;
import jakarta.persistence.PersistenceException;
import jakarta.servlet.http.HttpServletRequest;
import org.hibernate.HibernateException;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.orm.jpa.JpaSystemException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.sql.SQLException;
import java.time.Instant;
import java.util.Map;
import java.util.UUID;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<?> handleIntegrity(DataIntegrityViolationException ex) {
        String traceId = UUID.randomUUID().toString();
        SQLException sql = findCause(ex, SQLException.class);

        String sqlState = sql != null ? sql.getSQLState() : null;
        Integer vendorCode = sql != null ? sql.getErrorCode() : null;

        // log full exception internally
        // log.error("DB integrity error traceId={}", traceId, ex);

        if ("23505".equals(sqlState)) { // UNIQUE
            return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of(
                    "type", "already_exists",
                    "message", "A record with the same value already exists.",
                    "sqlState", sqlState,
                    "vendorCode", vendorCode,
                    "traceId", traceId
            ));
        }

        if ("23502".equals(sqlState)) { // NOT NULL
            return ResponseEntity.badRequest().body(Map.of(
                    "type", "validation_error",
                    "message", "A required field is missing.",
                    "sqlState", sqlState,
                    "vendorCode", vendorCode,
                    "traceId", traceId
            ));
        }

        if ("23503".equals(sqlState)) { // FK
            return ResponseEntity.badRequest().body(Map.of(
                    "type", "fk_violation",
                    "message", "Invalid reference (related record not found or in use).",
                    "sqlState", sqlState,
                    "vendorCode", vendorCode,
                    "traceId", traceId
            ));
        }

        if ("23514".equals(sqlState)) { // CHECK
            return ResponseEntity.badRequest().body(Map.of(
                    "type", "check_violation",
                    "message", "Invalid value (check constraint failed).",
                    "sqlState", sqlState,
                    "vendorCode", vendorCode,
                    "traceId", traceId
            ));
        }

        // fallback for other integrity errors
        return ResponseEntity.badRequest().body(Map.of(
                "type", "constraint_violation",
                "message", "Database constraint violation.",
                "sqlState", sqlState,
                "vendorCode", vendorCode,
                "traceId", traceId
        ));
    }

    @ExceptionHandler({ DataAccessException.class, SQLException.class })
    public ResponseEntity<?> handleOtherDb(Exception ex) {
        String traceId = UUID.randomUUID().toString();
        SQLException sql = findCause(ex, SQLException.class);

        String sqlState = sql != null ? sql.getSQLState() : null;

        // log.error("DB error traceId={}", traceId, ex);

        // retryable-ish cases
        if ("40P01".equals(sqlState) || "40001".equals(sqlState)) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of(
                    "type", "transaction_conflict",
                    "message", "Transaction conflict. Please retry.",
                    "sqlState", sqlState,
                    "traceId", traceId
            ));
        }

        // connection problems
        if (sqlState != null && sqlState.startsWith("08")) {
            return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body(Map.of(
                    "type", "db_unavailable",
                    "message", "Database is temporarily unavailable.",
                    "sqlState", sqlState,
                    "traceId", traceId
            ));
        }

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of(
                "type", "db_error",
                "message", "A database error occurred.",
                "sqlState", sqlState,
                "traceId", traceId
        ));
    }

    private static <T extends Throwable> T findCause(Throwable ex, Class<T> type) {
        Throwable cur = ex;
        while (cur != null) {
            if (type.isInstance(cur)) return type.cast(cur);
            cur = cur.getCause();
        }
        return null;
    }
    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<ApiErrorResponse> handleBusiness(
            BusinessException ex,
            HttpServletRequest request
    ) {
        return build(
                HttpStatus.BAD_REQUEST,
                ex.getMessage(),
                request
        );
    }

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<ApiErrorResponse> handleNotFound(
            NotFoundException ex,
            HttpServletRequest request
    ) {
        return build(
                HttpStatus.NOT_FOUND,
                ex.getMessage(),
                request
        );
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiErrorResponse> handleGeneric(
            Exception ex,
            HttpServletRequest request
    ) {
        return build(
                HttpStatus.INTERNAL_SERVER_ERROR,
                "Unexpected error",
                request
        );
    }

    private ResponseEntity<ApiErrorResponse> build(
            HttpStatus status,
            String message,
            HttpServletRequest request
    ) {
        return ResponseEntity.status(status).body(
                new ApiErrorResponse(
                        false,
                        status.value(),
                        status.getReasonPhrase(),
                        message,
                        request.getRequestURI(),
                        Instant.now()
                )
        );
    }
}
