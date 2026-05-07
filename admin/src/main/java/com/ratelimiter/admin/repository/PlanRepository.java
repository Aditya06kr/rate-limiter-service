package com.ratelimiter.admin.repository;

import com.ratelimiter.admin.entity.PlanEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface PlanRepository extends JpaRepository<PlanEntity, UUID> {
  Optional<PlanEntity> findByName(String name);
}
