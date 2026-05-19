package com.huyhoang25.saas.service;

import com.huyhoang25.saas.common.PageResponse;
import com.huyhoang25.saas.request.RegisterTenantRequest;
import com.huyhoang25.saas.response.TenantResponse;

public interface TenantService {

    void registerTenant(final RegisterTenantRequest request);

    void approveTenant(final String tenantId);

    void activateTenant(final String tenantId);

    void deactivateTenant(final String tenantId);

    void suspendTenant(final String tenantId);

    PageResponse<TenantResponse> findAll(final int page, final int size);
}
