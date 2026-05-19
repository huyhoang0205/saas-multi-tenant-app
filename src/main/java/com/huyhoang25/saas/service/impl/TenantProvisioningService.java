package com.huyhoang25.saas.service.impl;

import javax.sql.DataSource;

import org.flywaydb.core.Flyway;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import com.huyhoang25.saas.entity.Tenant;
import com.huyhoang25.saas.service.ProvisioningService;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@AllArgsConstructor
@Slf4j
public class TenantProvisioningService implements ProvisioningService {

    private final JdbcTemplate jdbcTemplate;
    private final DataSource dataSource;

    @Override
    public void provisionTenant(Tenant tenant) {
        final String schemaName = "tenant_" + tenant.getCompanyCode().toLowerCase();

        try {
            log.info("Provisioning tenant: {} (schema: {})", tenant.getCompanyName(), schemaName);

            // 1. Create the Postgres schema
            createSchema(schemaName);
            log.info("Schema created successfully: {}", schemaName);

            // 2. Run Flyway migrations for this schema
            runTenantMigrations(schemaName);
            log.info("Tenant migrations completed successfully for schema: {}", schemaName);

            // 3. Initialize the default data (optional)
            initializeDefaultData(schemaName, tenant);

        } catch (Exception e) {
            log.error("Failed to provision tenant: {}", tenant.getCompanyName(), e);

            // rollback: drop schema creation
            try {
                dropSchema(schemaName);
            } catch (final Exception exp) {
                log.error("Failed to rollback schema creation for tenant: {}", tenant.getCompanyName(), e);
            }
        }
    }

    private void dropSchema(final String schemaName) {
        final String sql = String.format("DROP SCHEMA IF EXISTS %s CASCADE", schemaName);
        this.jdbcTemplate.execute(sql);
    }

    private void createSchema(final String schemaName) {
        final String sql = String.format("CREATE SCHEMA IF NOT EXISTS %s", schemaName);
        this.jdbcTemplate.execute(sql);
    }

    private void runTenantMigrations(final String schemaName) {
        log.info("Running tenant migrations for schema: {}", schemaName);

        final Flyway tenantFlyway = Flyway.configure()
                .dataSource(this.dataSource)
                .schemas(schemaName)
                .locations("classpath:db/migration/tenant")
                .baselineOnMigrate(true)
                .table("flyway_schema_history")
                .validateOnMigrate(true)
                .cleanDisabled(true)
                .load();

        log.info("Tenant migrations started");
        tenantFlyway.migrate();
        log.info("Tenant migrations completed");
    }

    private void initializeDefaultData(final String schemaName, final Tenant tenant) {
        log.info("Initializing default data for tenant: {}", tenant.getCompanyName());
        // here you can add default data initialization code
    }

}
