package com.agrofores.paltform.otp.model.dto.response;

import java.time.LocalDateTime;
import java.util.UUID;

public record OtpResponse(
        UUID challengeId,
        String message,
        LocalDateTime expiresAt,
        boolean requiresOtp
) {}
