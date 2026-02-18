package com.hostel.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.hostel.entity.Tenant;
import com.hostel.repository.TenantRepository;
import com.hostel.service.TenantService;

@Service
public class TenantServiceImpl implements TenantService {

    private final TenantRepository tenantRepository;

    public TenantServiceImpl(TenantRepository tenantRepository) {
        this.tenantRepository = tenantRepository;
    }

    @Override
    public List<Tenant> getAllTenants() {
        return tenantRepository.findAll();
    }

    @Override
    public Tenant getTenantById(Long id) {
        return tenantRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tenant not found"));
    }

    @Override
    public Tenant createTenant(Tenant tenant) {
        return tenantRepository.save(tenant);
    }

    @Override
    public Tenant updateTenant(Long id, Tenant tenant) {
        Tenant existing = getTenantById(id);
        existing.setName(tenant.getName());
        existing.setPhone(tenant.getPhone());
        return tenantRepository.save(existing);
    }

    @Override
    public void deleteTenant(Long id) {
        tenantRepository.deleteById(id);
    }
}
