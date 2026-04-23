package com.beans.lib_service_auth.service.impl;

import com.beans.lib_service_auth.dto.request.LoginRequest;
import com.beans.lib_service_auth.dto.request.RegisterRequest;
import com.beans.lib_service_auth.dto.request.VerifyOtpRequest;
import com.beans.lib_service_auth.dto.response.AuthResponse;
import com.beans.lib_service_auth.repository.IAuthRepository;
import com.beans.lib_service_auth.service.IAuthService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class AuthServiceImpl implements IAuthService {

    private final IAuthRepository  iAuthRepository;

    @Override
    public AuthResponse login(LoginRequest request) {
        return null;
    }

    @Override
    public void sendOtp(RegisterRequest request) {

    }

    @Override
    public AuthResponse register(VerifyOtpRequest request) {
        return null;
    }
}
