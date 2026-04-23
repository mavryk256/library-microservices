package com.beans.lib_service_auth.dto.request;

import com.beans.lib_service_auth.constant.AuthErrorCode;
import lombok.*;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class VerifyOtpRequest {

    @NotBlank(message = AuthErrorCode.AUTH_NOT_NULL + "|Email is not blank")
    @Email(message = AuthErrorCode.AUTH_INVALID_CREDENTIALS + "|Email is not in the correct format")
    private String email;

    @NotBlank(message = AuthErrorCode.AUTH_NOT_NULL + "|OTP is not null")
    @Size(min = 6, max = 6, message = AuthErrorCode.AUTH_INVALID_CREDENTIALS + "|OTP have 6 chars")
    private String otp;
}
