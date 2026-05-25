package com.saas.multitenant.dto;

public class LoginResponse {

    private String token;
    private Long tenantId;
    private String role;

    public LoginResponse(String token, Long tenantId, String role) {
        this.token = token;
        this.tenantId = tenantId;
        this.role = role;
    }

    public String getToken() {
        return token;
    }

    public Long getTenantId() {
        return tenantId;
    }

    public String getRole() {
        return role;
    }
}