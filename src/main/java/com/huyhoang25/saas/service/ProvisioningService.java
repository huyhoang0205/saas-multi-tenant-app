package com.huyhoang25.saas.service;

import com.huyhoang25.saas.entity.Tenant;

public interface ProvisioningService {

    void provisionTenant(final Tenant tenant);
}
