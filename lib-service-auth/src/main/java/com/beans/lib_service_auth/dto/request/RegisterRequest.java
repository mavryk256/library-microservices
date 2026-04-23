package com.beans.lib_service_auth.dto.request;

import com.beans.lib_service_auth.constant.AuthErrorCode;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Pattern;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RegisterRequest {

    @NotBlank(message = AuthErrorCode.AUTH_NOT_NULL + "|Full name must not be blank")
    private String fullName;

    @NotBlank(message = AuthErrorCode.AUTH_NOT_NULL + "|Phone number must not be blank")
    @Pattern(regexp = "^\\+?[0-9]{7,15}$",
            message = AuthErrorCode.AUTH_INVALID_CREDENTIALS + "|Invalid phone number format")
    private String phoneNumber;

    @NotBlank(message = AuthErrorCode.AUTH_NOT_NULL + "|Email must not be blank")
    @Email(message = AuthErrorCode.AUTH_INVALID_CREDENTIALS + "|Invalid email format")
    private String email;

    @NotBlank(message = AuthErrorCode.AUTH_NOT_NULL + "|Password must not be blank")
    @Pattern(regexp = "^(?=.*[A-Za-z])(?=.*\\d)[A-Za-z\\d]{8,}$",
            message = AuthErrorCode.AUTH_INVALID_CREDENTIALS +
                    "|Password must be at least 8 characters long and contain both letters and numbers")
    private String password;
}
