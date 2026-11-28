package com.agrofores.paltform.audit.aspect;

import com.agrofores.paltform.audit.annotation.Auditable;
import com.agrofores.paltform.audit.model.entity.AuditLog;
import com.agrofores.paltform.audit.model.entity.AuditStatus;
import com.agrofores.paltform.audit.service.interfaces.AuditService;
import com.agrofores.paltform.user.model.entity.User;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.time.LocalDateTime;

@Aspect
@Component
@RequiredArgsConstructor
public class AuditAspect {

    private final AuditService auditService;

    private final HttpServletRequest request;

    @AfterReturning("@annotation(auditable)")
    public void success(
            JoinPoint jp,
            Auditable auditable
    ) {
        saveAuditLog(jp, auditable, AuditStatus.SUCCESS);
    }
    @AfterThrowing(
            pointcut = "@annotation(auditable)",
            throwing = "exception"
    )
    public void failure(
            JoinPoint jp,
            Auditable auditable,
            Throwable exception
    ) {
        saveAuditLog(jp, auditable, AuditStatus.FAILED);
    }
    private void saveAuditLog(
            JoinPoint jp,
            Auditable auditable,
            AuditStatus status
    ) {

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        User user = null;

        if (authentication != null &&
                authentication.isAuthenticated() &&
                authentication.getPrincipal() instanceof User authenticatedUser) {
            user = authenticatedUser;
        }


        HttpServletRequest request =
                ((ServletRequestAttributes) RequestContextHolder
                        .currentRequestAttributes())
                        .getRequest();

        AuditLog log = AuditLog.builder()
                .username(user != null ? user.getUsername() : "ANONYMOUS")
                .action(auditable.action())
                .module(auditable.module())
                .description(auditable.description())
                .endpoint(request.getRequestURI())
                .method(request.getMethod())
                .ipAddress(request.getRemoteAddr())
                .userAgent(request.getHeader("User-Agent"))
                .status(status)
                .createdAt(LocalDateTime.now())
                .user(user)
                .build();

        auditService.save(log);
    }
}
