package com.saas.multitenant.repository;

import com.saas.multitenant.entity.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<AppUser, Long> {

    Optional<AppUser> findByEmailAndTenantId(String email, Long tenantId);

    List<AppUser> findByTenantId(Long tenantId);
}