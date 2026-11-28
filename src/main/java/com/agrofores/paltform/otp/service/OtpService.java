package com.agrofores.paltform.otp.service;

import com.agrofores.paltform.auth.model.dto.AuthResponse;
import com.agrofores.paltform.auth.model.dto.AuthResponseData;
import com.agrofores.paltform.common.exception.BusinessException;
import com.agrofores.paltform.common.exception.OtpVerificationException;
import com.agrofores.paltform.common.service.EmailService;
import com.agrofores.paltform.common.service.JwtTokenService;
import com.agrofores.paltform.otp.mapper.OtpMapper;
import com.agrofores.paltform.otp.model.dto.request.OtpVerifyRequest;
import com.agrofores.paltform.otp.model.dto.response.OtpResponse;
import com.agrofores.paltform.otp.model.dto.response.OtpVerificationResponse;
import com.agrofores.paltform.otp.model.entity.Otp;
import com.agrofores.paltform.otp.repository.OtpRepository;
import com.agrofores.paltform.user.model.entity.User;
import com.agrofores.paltform.user.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class OtpService {

    private final OtpRepository otpRepository;
    private final EmailService emailService;
    private final PasswordEncoder passwordEncoder;
    private final OtpMapper otpMapper;
    private final UserRepository userRepository;
    private final JwtTokenService jwtTokenService;

    private final SecureRandom secureRandom = new SecureRandom();

    private static final int OTP_LENGTH = 6;
    private static final int OTP_EXPIRATION = 5;
    private static final int MAX_ATTEMPTS = 5;
    private static final int RESEND_COOLDOWN_SECONDS = 30;

    // Generate 6 digit OTP
    private String generateOtp() {

        return String.format(
                "%06d",
                secureRandom.nextInt(1_000_000)
        );
    }

    // Create and send OTP
    @Transactional
    public OtpResponse createOtp(User user) {

        LocalDateTime now = LocalDateTime.now();

        // Invalidate previous OTPs
        otpRepository.invalidatePendingOtps(
                user.getId(),
                now
        );

        String otp = generateOtp();

        Otp emailOtp = Otp.builder()
                .challengeId(UUID.randomUUID())
                .user(user)
                .otpHash(passwordEncoder.encode(otp))
                .createdAt(now)
                .expiresAt(now.plusMinutes(OTP_EXPIRATION))
                .attempts(0)
                .used(false)
                .build();

        Otp savedOtp = otpRepository.save(emailOtp);

        // Send email
        emailService.sendOtpEmail(
                user.getEmail(),
                otp
        );

        return otpMapper.toResponse(savedOtp);
    }

    @Transactional(dontRollbackOn = OtpVerificationException.class)
    public AuthResponse verifyOtp(
            OtpVerifyRequest request) {

        Otp otp = otpRepository
                .findByChallengeIdForUpdate(
                        request.challengeId()
                )
                .orElseThrow(() ->
                        new OtpVerificationException(
                                "Invalid or expired OTP"
                        )
                );

        LocalDateTime now = LocalDateTime.now();

        if (otp.isUsed() ||
                !otp.getExpiresAt().isAfter(now)) {

            throw new OtpVerificationException(
                    "Invalid or expired OTP"
            );
        }

        if (otp.getAttempts() >= MAX_ATTEMPTS) {

            otp.setUsed(true);
            otp.setUsedAt(now);

            throw new OtpVerificationException(
                    "Maximum attempts exceeded"
            );
        }

        // Check OTP
        if (!passwordEncoder.matches(
                request.otp(),
                otp.getOtpHash())) {

            otp.setAttempts(otp.getAttempts() + 1);

            if (otp.getAttempts() >= MAX_ATTEMPTS) {
                otp.setUsed(true);
                otp.setUsedAt(now);
            }

            throw new OtpVerificationException(
                    "Invalid OTP"
            );
        }
        User user = userRepository.findByEmail(otp.getUser().getEmail()).orElseThrow(()-> new BusinessException("Email or Password are not correct"));

        String token = jwtTokenService.generateToken(user);

        otp.setUsed(true);
        otp.setUsedAt(now);
        return AuthResponse.success(
                AuthResponseData.builder()
                        .accessToken(token)
                        .userId(user.getId())
                        .build()
        );

    }
    @Transactional
    public OtpResponse resendOtp(UUID challengeId) {

        LocalDateTime now = LocalDateTime.now();

        // Find the previous OTP
        Otp oldOtp = otpRepository
                .findByChallengeIdForUpdate(challengeId)
                .orElseThrow(() ->
                        new OtpVerificationException(
                                "Invalid OTP challenge"
                        )
                );

        // Check if OTP was already used
        if (oldOtp.isUsed()) {
            throw new OtpVerificationException(
                    "This OTP challenge is no longer valid"
            );
        }

        // Check resend cooldown
        LocalDateTime nextResendTime = oldOtp.getCreatedAt()
                .plusSeconds(RESEND_COOLDOWN_SECONDS);

        if (now.isBefore(nextResendTime)) {
            throw new OtpVerificationException(
                    "Please wait before requesting another OTP"
            );
        }

        // Invalidate old OTP
        oldOtp.setUsed(true);
        oldOtp.setUsedAt(now);

        otpRepository.save(oldOtp);

        // Generate a new OTP challenge
        return createOtp(oldOtp.getUser());
    }
}
