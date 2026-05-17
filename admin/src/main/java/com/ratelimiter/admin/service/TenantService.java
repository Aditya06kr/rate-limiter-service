package com.ratelimiter.admin.service;

import com.ratelimiter.common.dto.TenantRequest;
import com.ratelimiter.common.dto.TenantResponse;
import com.ratelimiter.persistence.entity.TenantEntity;
import com.ratelimiter.persistence.repository.TenantRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TenantService {

  public final TenantRepository tenantRepository;

  @Transactional
  public TenantResponse create(TenantRequest request) {
    if(tenantRepository.existsByEmail(request.getEmail())) {
      throw new IllegalArgumentException("Tenant with email already exists: " + request.getEmail());
    }

    TenantEntity entity = new TenantEntity();
    entity.setName(request.getName());
    entity.setEmail(request.getEmail());
    entity.setActive(true);
    TenantEntity saved = tenantRepository.save(entity);
    return toResponse(saved);
  }

  @Transactional(readOnly = true)
  public TenantResponse getById(UUID id) {
    TenantEntity entity = tenantRepository.findById(id)
      .orElseThrow(() -> new IllegalArgumentException("Tenant not found with id: " + id));
    return toResponse(entity);
  }

  public TenantResponse toResponse(TenantEntity entity) {
    return TenantResponse.builder()
      .id(entity.getId())
      .name(entity.getName())
      .email(entity.getEmail())
      .active(entity.getActive())
      .createdAt(entity.getCreatedAt())
      .updatedAt(entity.getUpdatedAt())
      .build();
  }
}
