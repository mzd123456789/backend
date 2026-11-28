package com.agrofores.paltform.otp.mapper;

import com.agrofores.paltform.otp.model.dto.response.OtpResponse;
import com.agrofores.paltform.otp.model.dto.response.OtpVerificationResponse;
import com.agrofores.paltform.otp.model.entity.Otp;
import org.springframework.stereotype.Component;

@Component
public class OtpMapper {

    public OtpResponse toResponse(Otp otp) {

        return new OtpResponse(
                otp.getChallengeId(),
                "OTP sent successfully",
                otp.getExpiresAt(),
                true
        );
    }

    public OtpVerificationResponse toVerificationResponse() {

        return new OtpVerificationResponse(
                "OTP verified successfully",
                true
        );
    }
}
