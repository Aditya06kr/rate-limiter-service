package com.ratelimiter.admin.service;

import com.ratelimiter.common.dto.ApiKeyRequest;
import com.ratelimiter.common.dto.ApiKeyResponse;
import com.ratelimiter.persistence.entity.ApiKeyEntity;
import com.ratelimiter.persistence.repository.ApiKeyRepository;
import com.ratelimiter.persistence.repository.TenantRepository;
import com.ratelimiter.security.ApiKeyHashingService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ApiKeyService {

  private final ApiKeyRepository apiKeyRepository;
  private final TenantRepository tenantRepository;
  private final ApiKeyHashingService apiKeyHashingService;

  @Transactional
  public ApiKeyResponse generate(ApiKeyRequest request) {
    if (!tenantRepository.existsById(request.getTenantId())) {
      throw new IllegalArgumentException("Tenant not found: " + request.getTenantId());
    }

    String rawKey = UUID.randomUUID().toString().replace("-", "")
      + UUID.randomUUID().toString().replace("-", "");

    ApiKeyEntity entity = new ApiKeyEntity();
    entity.setTenantId(request.getTenantId());
    entity.setName(request.getName());
    entity.setKeyHash(apiKeyHashingService.hash(rawKey));  // ← goes through the service
    entity.setActive(true);
    entity.setExpiresAt(request.getExpiresAt());
    apiKeyRepository.save(entity);

    return ApiKeyResponse.builder()
      .id(entity.getId())
      .tenantId(entity.getTenantId())
      .name(entity.getName())
      .rawKey(rawKey)
      .active(entity.getActive())
      .expiresAt(entity.getExpiresAt())
      .createdAt(entity.getCreatedAt())
      .updatedAt(entity.getUpdatedAt())
      .build();
  }
}