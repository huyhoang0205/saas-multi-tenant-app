package com.huyhoang25.saas.mapper;

import java.time.LocalDateTime;

import org.springframework.stereotype.Component;

import com.huyhoang25.saas.entity.Tenant;
import com.huyhoang25.saas.request.RegisterTenantRequest;
import com.huyhoang25.saas.response.TenantResponse;

@Component
public class TenantMapper {

    public Tenant toEntity(final RegisterTenantRequest request) {
        return Tenant.builder()
                .companyName(request.getCompanyName())
                .companyCode(request.getCompanyCode())
                .createdAt(LocalDateTime.now())
                .email(request.getEmail())
                .adminFullName(request.getAdminFullName())
                .adminEmail(request.getAdminEmail())
                .adminUsername(request.getAdminUsername())
                .deleted(false)
                .build();
    }
    
    public TenantResponse toResponse(final Tenant tenant) {
        return TenantResponse.builder()
                .tenantId(tenant.getId())
                .companyName(tenant.getCompanyName())
                .companyCode(tenant.getCompanyCode())
                .email(tenant.getEmail())
                .adminFullName(tenant.getAdminFullName())
                .adminEmail(tenant.getAdminEmail())
                .adminUsername(tenant.getAdminUsername())
                .adminPassword(tenant.getAdminPassword())
                .createdAt(tenant.getCreatedAt())
                .status(tenant.getStatus())
                .build();
    }

}
