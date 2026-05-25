package com.saas.multitenant.service;

import com.saas.multitenant.dto.UserRequest;
import com.saas.multitenant.entity.AppUser;
import com.saas.multitenant.entity.Role;
import com.saas.multitenant.entity.Tenant;
import com.saas.multitenant.exception.ResourceNotFoundException;
import com.saas.multitenant.repository.TenantRepository;
import com.saas.multitenant.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final TenantRepository tenantRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository,
                       TenantRepository tenantRepository,
                       PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.tenantRepository = tenantRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public AppUser createUser(UserRequest request) {
        Tenant tenant = tenantRepository.findById(request.getTenantId())
                .orElseThrow(() -> new ResourceNotFoundException("Tenant not found"));

        AppUser user = new AppUser();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(Role.valueOf(request.getRole().toUpperCase()));
        user.setTenant(tenant);

        return userRepository.save(user);
    }

    public List<AppUser> getUsersByTenant(Long tenantId) {
        return userRepository.findByTenantId(tenantId);
    }
}