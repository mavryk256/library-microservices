package com.beans.lib_service_auth.dto.request;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateUserRequest {
    private Long id;
    private String fullName;
    private String userCode;
    private String isActive;
    private String createdAt;
}
