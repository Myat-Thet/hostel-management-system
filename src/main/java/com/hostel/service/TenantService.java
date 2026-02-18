package com.hostel.service;

import java.util.List;
import com.hostel.entity.Tenant;

public interface TenantService {

    List<Tenant> getAllTenants();

    Tenant getTenantById(Long id);

    Tenant createTenant(Tenant tenant);

    Tenant updateTenant(Long id, Tenant tenant);

    void deleteTenant(Long id);
}

