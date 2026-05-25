package com.saas.multitenant.controller;

import com.saas.multitenant.dto.LoginRequest;
import com.saas.multitenant.dto.LoginResponse;
import com.saas.multitenant.entity.AppUser;
import com.saas.multitenant.repository.UserRepository;
import com.saas.multitenant.security.JwtService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthController(UserRepository userRepository,
                          PasswordEncoder passwordEncoder,
                          JwtService jwtService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request) {

        AppUser user = userRepository.findByEmailAndTenantId(request.getEmail(), request.getTenantId())
                .orElseThrow(() -> new RuntimeException("Invalid email or tenant"));

        boolean passwordMatches = passwordEncoder.matches(request.getPassword(), user.getPassword());

        if (!passwordMatches) {
            throw new RuntimeException("Invalid password");
        }

        String token = jwtService.generateToken(
                user.getEmail(),
                user.getTenant().getId(),
                user.getRole().name()
        );

        return new LoginResponse(token, user.getTenant().getId(), user.getRole().name());
    }
}