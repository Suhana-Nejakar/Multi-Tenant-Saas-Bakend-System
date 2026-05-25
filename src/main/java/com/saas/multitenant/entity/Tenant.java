package com.saas.multitenant.entity;

import jakarta.persistence.*;

@Entity
public class Tenant {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String tenantCode;

    @Enumerated(EnumType.STRING)
    private TenantStatus status;

    public Tenant() {
    }

    public Tenant(String name, String tenantCode, TenantStatus status) {
        this.name = name;
        this.tenantCode = tenantCode;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getTenantCode() {
        return tenantCode;
    }

    public TenantStatus getStatus() {
        return status;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setTenantCode(String tenantCode) {
        this.tenantCode = tenantCode;
    }

    public void setStatus(TenantStatus status) {
        this.status = status;
    }
}