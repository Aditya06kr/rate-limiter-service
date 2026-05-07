package com.ratelimiter.admin.repository;

import com.ratelimiter.admin.entity.TenantEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface TenantRepository extends JpaRepository<TenantEntity, UUID> {
  Optional<TenantEntity> findByEmail(String email);
  boolean existsByEmail(String email);
}
