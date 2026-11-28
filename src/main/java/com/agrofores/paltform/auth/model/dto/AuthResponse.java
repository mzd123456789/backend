package com.agrofores.paltform.auth.model.dto;

import com.agrofores.paltform.common.dto.ApiResponse;
import lombok.Builder;

@Builder
public class AuthResponse extends ApiResponse<AuthResponseData> {
    public AuthResponse() {
        super();
    }

    public AuthResponse(
            boolean success,
            String message,
            AuthResponseData data,
            Integer statusCode
    ) {
        super(success, message, data, statusCode);
    }
    public static AuthResponse success(AuthResponseData data) {
        return new AuthResponse(true, "Authentication successful", data, 200);
    }

    public static AuthResponse invalidCredentials() {
        return new AuthResponse(false, "Invalid email or password", null, 401);
    }
}
