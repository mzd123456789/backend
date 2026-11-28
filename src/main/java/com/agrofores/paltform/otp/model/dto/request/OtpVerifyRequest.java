package com.agrofores.paltform.otp.model.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

import java.util.UUID;

public record OtpVerifyRequest(
        UUID challengeId,
        @NotBlank
        @Pattern(regexp = "\\d{6}")
        String otp
) {}
