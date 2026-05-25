package com.saas.multitenant.dto;

import jakarta.validation.constraints.NotBlank;

public class TenantRequest {

    @NotBlank
    private String name;

    @NotBlank
    private String tenantCode;

    public String getName() {
        return name;
    }

    public String getTenantCode() {
        return tenantCode;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setTenantCode(String tenantCode) {
        this.tenantCode = tenantCode;
    }
}