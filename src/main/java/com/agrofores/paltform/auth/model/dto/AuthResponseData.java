package com.agrofores.paltform.auth.model.dto;

import lombok.Builder;
import lombok.Data;

import java.util.UUID;

@Data
@Builder
public class AuthResponseData {
    private String accessToken;
    private String refreshToken;
    private UUID userId;

    public AuthResponseData() {}

    public AuthResponseData(String accessToken, String refreshToken,UUID userId) {
        this.accessToken = accessToken;
        this.refreshToken = refreshToken;
        this.userId = userId;
    }
}
