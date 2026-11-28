package com.agrofores.paltform.common.exception.model;

import java.time.Instant;

public record ApiErrorResponse(
        boolean success,
        int status,
        String error,
        String message,
        String path,
        Instant timestamp
) {
    public ApiErrorResponse {
        if (timestamp == null) {
            timestamp = Instant.now();
        }success = false;
    }
}