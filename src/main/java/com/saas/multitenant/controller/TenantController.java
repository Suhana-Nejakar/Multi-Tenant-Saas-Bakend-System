package com.saas.multitenant.controller;

import com.saas.multitenant.dto.TenantRequest;
import com.saas.multitenant.entity.Tenant;
import com.saas.multitenant.service.TenantService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tenants")
public class TenantController {

    private final TenantService tenantService;

    public TenantController(TenantService tenantService) {
        this.tenantService = tenantService;
    }

    @PostMapping
    public Tenant createTenant(@Valid @RequestBody TenantRequest request) {
        return tenantService.createTenant(request);
    }

    @GetMapping
    public List<Tenant> getTenants() {
        return tenantService.getAllTenants();
    }

    @PutMapping("/{id}/activate")
    public Tenant activateTenant(@PathVariable Long id) {
        return tenantService.activateTenant(id);
    }

    @PutMapping("/{id}/deactivate")
    public Tenant deactivateTenant(@PathVariable Long id) {
        return tenantService.deactivateTenant(id);
    }
}