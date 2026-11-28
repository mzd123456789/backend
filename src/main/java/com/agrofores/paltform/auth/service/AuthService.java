package com.agrofores.paltform.auth.service;

import com.agrofores.paltform.audit.annotation.Auditable;
import com.agrofores.paltform.audit.model.entity.AuditAction;
import com.agrofores.paltform.audit.model.entity.AuditModule;
import com.agrofores.paltform.auth.model.dto.AuthRequest;
import com.agrofores.paltform.auth.model.dto.AuthResponse;
import com.agrofores.paltform.auth.model.dto.AuthResponseData;
import com.agrofores.paltform.common.exception.BusinessException;
import com.agrofores.paltform.common.service.JwtTokenService;
import com.agrofores.paltform.otp.model.dto.response.OtpResponse;
import com.agrofores.paltform.otp.service.OtpService;
import com.agrofores.paltform.user.model.entity.User;
import com.agrofores.paltform.user.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private final OtpService otpService;

    @Autowired
    private JwtTokenService  jwtTokenService;

    public AuthService(OtpService otpService) {
        this.otpService = otpService;
    }

    @Auditable(
            action = AuditAction.LOGIN,
            module = AuditModule.USER,
            description = "Login"
    )
    public OtpResponse authenticate(AuthRequest authRequest) {

        try {

            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            authRequest.getEmail(),
                            authRequest.getPassword()
                    )
            );

            User user = userRepository
                    .findByEmail(authRequest.getEmail())
                    .orElseThrow(() ->
                            new BusinessException(
                                    "Email or password are incorrect"
                            )
                    );


            return otpService.createOtp(user);


        } catch (DisabledException e) {

            throw new BusinessException(
                    "Please check your email to confirm it."
            );

        } catch (BadCredentialsException e) {

            throw new BusinessException(
                    "Email or password are incorrect"
            );

        }
    }



}
