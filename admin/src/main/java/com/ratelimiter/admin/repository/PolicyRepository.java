package com.ratelimiter.admin.repository;

import com.ratelimiter.admin.entity.PolicyEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface PolicyRepository extends JpaRepository<PolicyEntity, UUID> {
  List<PolicyEntity> findByTenantId(UUID tenantId);
  List<PolicyEntity> findByTenantIdAndActiveTrue(UUID tenantId);
}