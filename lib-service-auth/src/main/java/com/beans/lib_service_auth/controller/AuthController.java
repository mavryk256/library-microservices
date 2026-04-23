package com.beans.lib_service_auth.controller;

import com.beans.lib_common.dto.response.ApiResponse;
import com.beans.lib_service_auth.dto.request.LoginRequest;
import com.beans.lib_service_auth.dto.request.RegisterRequest;
import com.beans.lib_service_auth.dto.request.VerifyOtpRequest;
import com.beans.lib_service_auth.dto.response.AuthResponse;
import com.beans.lib_service_auth.service.IAuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final IAuthService iAuthService;

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<AuthResponse>> login(@Valid @RequestBody LoginRequest request) {
        AuthResponse authResponse = iAuthService.login(request);
        return ResponseEntity.ok(ApiResponse.success("Login successful", authResponse));
    }

    @PostMapping("/register/send-otp")
    public ResponseEntity<ApiResponse<?>> sendOtp(@Valid @RequestBody RegisterRequest request) {
        iAuthService.sendOtp(request);
        return ResponseEntity.ok(ApiResponse.success("Send otp successful", null));
    }

    @PostMapping("/register/verify-otp")
    public ResponseEntity<ApiResponse<?>> register(@Valid @RequestBody VerifyOtpRequest request) {
        AuthResponse response = iAuthService.register(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Send otp successful", response));
    }
}
