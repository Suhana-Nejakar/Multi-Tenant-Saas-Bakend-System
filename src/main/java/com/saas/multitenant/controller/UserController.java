package com.saas.multitenant.controller;

import com.saas.multitenant.dto.UserRequest;
import com.saas.multitenant.entity.AppUser;
import com.saas.multitenant.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public AppUser createUser(@Valid @RequestBody UserRequest request) {
        return userService.createUser(request);
    }

    @GetMapping
    public List<AppUser> getUsers(HttpServletRequest request) {
        Long tenantId = (Long) request.getAttribute("tenantId");
        return userService.getUsersByTenant(tenantId);
    }
}