package com.agrofores.paltform.otp.model.dto.response;

public record OtpVerificationResponse(
        String message,
        boolean verified
) {}
