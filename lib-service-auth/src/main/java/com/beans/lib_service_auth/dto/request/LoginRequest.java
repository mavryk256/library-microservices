package com.beans.lib_service_auth.dto.request;

import com.beans.lib_service_auth.constant.AuthErrorCode;
import lombok.*;

import javax.validation.constraints.NotBlank;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoginRequest {

    @NotBlank(message = AuthErrorCode.AUTH_NOT_NULL + "|Username must not be blank")
    private String username;

    @NotBlank(message = AuthErrorCode.AUTH_NOT_NULL + "|Password must not be blank")
    private String password;
}
