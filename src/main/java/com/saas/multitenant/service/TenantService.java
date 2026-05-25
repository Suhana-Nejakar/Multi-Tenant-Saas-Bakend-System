package com.saas.multitenant.service;

import com.saas.multitenant.dto.TenantRequest;
import com.saas.multitenant.entity.Tenant;
import com.saas.multitenant.entity.TenantStatus;
import com.saas.multitenant.exception.ResourceNotFoundException;
import com.saas.multitenant.repository.TenantRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TenantService {

    private final TenantRepository tenantRepository;

    public TenantService(TenantRepository tenantRepository) {
        this.tenantRepository = tenantRepository;
    }

    public Tenant createTenant(TenantRequest request) {
        Tenant tenant = new Tenant();
        tenant.setName(request.getName());
        tenant.setTenantCode(request.getTenantCode());
        tenant.setStatus(TenantStatus.ACTIVE);

        return tenantRepository.save(tenant);
    }

    public List<Tenant> getAllTenants() {
        return tenantRepository.findAll();
    }

    public Tenant activateTenant(Long id) {
        Tenant tenant = tenantRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Tenant not found"));

        tenant.setStatus(TenantStatus.ACTIVE);
        return tenantRepository.save(tenant);
    }

    public Tenant deactivateTenant(Long id) {
        Tenant tenant = tenantRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Tenant not found"));

        tenant.setStatus(TenantStatus.INACTIVE);
        return tenantRepository.save(tenant);
    }
}