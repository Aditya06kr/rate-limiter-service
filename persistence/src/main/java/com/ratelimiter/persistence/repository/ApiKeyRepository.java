package com.ratelimiter.persistence.repository;

import com.ratelimiter.persistence.entity.ApiKeyEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface ApiKeyRepository extends JpaRepository<ApiKeyEntity, UUID> {
  Optional<ApiKeyEntity> findByKeyHash(String keyHash);
  List<ApiKeyEntity> findByTenantId(UUID tenantId);
}