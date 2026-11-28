package com.agrofores.paltform.auth.controller;

import com.agrofores.paltform.auth.model.dto.AuthRequest;
import com.agrofores.paltform.auth.model.dto.AuthResponse;
import com.agrofores.paltform.auth.service.AuthService;
import com.agrofores.paltform.common.exception.NotFoundException;
import com.agrofores.paltform.otp.model.dto.response.OtpResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.web.bind.annotation.*;

import java.time.Duration;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    @Autowired
    private AuthService authService;


    @PostMapping("/login")
    public ResponseEntity<OtpResponse> login(
            @RequestBody AuthRequest authRequest) {

        var response = authService.authenticate(authRequest);


        return ResponseEntity.ok()
                .body(response);
    }


}
