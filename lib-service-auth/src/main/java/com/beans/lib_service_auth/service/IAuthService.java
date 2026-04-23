package com.beans.lib_service_auth.service;

import com.beans.lib_service_auth.dto.request.LoginRequest;
import com.beans.lib_service_auth.dto.request.RegisterRequest;
import com.beans.lib_service_auth.dto.request.VerifyOtpRequest;
import com.beans.lib_service_auth.dto.response.AuthResponse;

import javax.validation.Valid;

public interface IAuthService {
    AuthResponse login(@Valid LoginRequest request);

    void sendOtp(@Valid RegisterRequest request);

    AuthResponse register(@Valid VerifyOtpRequest request);
}
