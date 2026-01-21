package com.otp.controller;

import com.otp.dto.AuthResponse;
import com.otp.dto.OtpRequest;
import com.otp.dto.OtpVerifyRequest;
import com.otp.model.SessionEntry;
import com.otp.service.OtpService;
import com.otp.service.TokenService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/auth")
@CrossOrigin
public class AuthController {

    private final OtpService otpService;
    private final TokenService tokenService;

    public AuthController(OtpService otpService, TokenService tokenService) {
        this.otpService = otpService;
        this.tokenService = tokenService;
    }

    @PostMapping("/request-otp")
    public Map<String, String> requestOtp(@RequestBody OtpRequest request) {
        otpService.generateOtp(request.getIdentifier());
        return Map.of("message", "OTP sent successfully");
    }


    @PostMapping("/verify-otp")
    public AuthResponse verifyOtp(@RequestBody OtpVerifyRequest request) {
        otpService.validateOtp(request.getIdentifier(), request.getOtp());
        String token = tokenService.generateToken(request.getIdentifier());
        return new AuthResponse(token);
    }

    @GetMapping("/me")
    public Map<String, String> getMe(
            @RequestHeader("Authorization") String authHeader) {

        String token = authHeader.replace("Bearer ", "");
        SessionEntry session = tokenService.validateToken(token);

        return Map.of(
                "identifier", session.getIdentifier(),
                "status", "LOGGED_IN"
        );
    }
}
