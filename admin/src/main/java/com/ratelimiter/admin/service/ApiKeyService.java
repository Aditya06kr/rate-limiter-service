package com.ratelimiter.admin.service;

import com.ratelimiter.admin.dto.ApiKeyRequest;
import com.ratelimiter.admin.dto.ApiKeyResponse;
import com.ratelimiter.admin.entity.ApiKeyEntity;
import com.ratelimiter.admin.repository.ApiKeyRepository;
import com.ratelimiter.admin.repository.TenantRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ApiKeyService {

  private final ApiKeyRepository apiKeyRepository;
  private final TenantRepository tenantRepository;
  private final BCryptPasswordEncoder passwordEncoder;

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
    entity.setKeyHash(passwordEncoder.encode(rawKey));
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