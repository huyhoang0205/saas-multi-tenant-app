package com.huyhoang25.saas.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.huyhoang25.saas.entity.Tenant;

public interface TenantRepository extends JpaRepository<Tenant, String> {

    boolean existsByCompanyCode(String companyCode);

    boolean existsByEmail(String email);
}