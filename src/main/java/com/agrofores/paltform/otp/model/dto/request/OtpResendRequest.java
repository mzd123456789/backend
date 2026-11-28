package com.agrofores.paltform.otp.model.dto.request;


import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record OtpResendRequest(
        @NotNull UUID challengeId
) {}