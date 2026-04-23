package com.beans.lib_service_auth.repository;

import com.beans.lib_service_auth.model.AuthUser;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IAuthRepository extends JpaRepository<AuthUser, Long> {
}
