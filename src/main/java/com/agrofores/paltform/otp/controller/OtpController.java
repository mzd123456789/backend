package com.agrofores.paltform.otp.controller;

import com.agrofores.paltform.auth.model.dto.AuthResponse;
import com.agrofores.paltform.otp.model.dto.request.OtpResendRequest;
import com.agrofores.paltform.otp.model.dto.request.OtpVerifyRequest;
import com.agrofores.paltform.otp.model.dto.response.OtpResponse;
import com.agrofores.paltform.otp.model.dto.response.OtpVerificationResponse;
import com.agrofores.paltform.otp.service.OtpService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth/otp")
@RequiredArgsConstructor
public class OtpController {

    private final OtpService otpService;

    @PostMapping("/verify")
    public ResponseEntity<AuthResponse> verifyOtp(
            @Valid @RequestBody OtpVerifyRequest request) {

        return ResponseEntity.ok(
                otpService.verifyOtp(request)
        );
    }
    @PostMapping("/resend")
    public ResponseEntity<OtpResponse> resendOtp(
            @RequestBody OtpResendRequest request
    ) {
        return ResponseEntity.ok(
                otpService.resendOtp(request.challengeId())
        );
    }
}
