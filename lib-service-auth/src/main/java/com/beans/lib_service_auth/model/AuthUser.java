package com.beans.lib_service_auth.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "auth_users")
@Entity
public class AuthUser {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "auth_users_seq_gen")
    @SequenceGenerator(name = "auth_users_seq_gen", sequenceName = "auth_users_seq", allocationSize = 1)
    @Column(name = "id")
    private Long id;

    @Column(name = "phone_number", unique = true, length = 15)
    private String phoneNumber;

    @Column(name = "email", unique = true)
    private String email;

    @Column(name = "password")
    private String password;

    @Column(name = "role_id")
    private Short roleId;

    @Column(name = "is_active")
    private boolean isActive;

    @Column(name = "created_at")
    private LocalDate createdAt;
}
