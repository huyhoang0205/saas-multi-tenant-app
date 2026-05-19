package com.huyhoang25.saas.config;

import org.aspectj.lang.annotation.Before;
import org.hibernate.Session;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

// @Aspect
// @Component
public class TenantHibernateFilter {

    @PersistenceContext
    private EntityManager entityManager;

    @Before("execution(* com.huyhoang25.saas.service.*.*(..))")
    public void activateFilter() {
        final String tenantId = TenantContext.getCurrentTenant();
        if (tenantId != null) {
            final Session session = entityManager.unwrap(Session.class);

            // Activate the filter to inject tenant id
            session.enableFilter("tenantFilter")
                    .setParameter("tenantId", tenantId);
        }
    }
}
