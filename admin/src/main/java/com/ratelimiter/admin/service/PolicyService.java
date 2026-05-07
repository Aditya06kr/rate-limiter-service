package com.ratelimiter.admin.service;

import com.ratelimiter.admin.dto.PolicyRequest;
import com.ratelimiter.admin.dto.PolicyResponse;
import com.ratelimiter.admin.entity.PolicyEntity;
import com.ratelimiter.admin.repository.PolicyRepository;
import com.ratelimiter.admin.repository.TenantRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PolicyService {

  private final PolicyRepository policyRepository;
  private final TenantRepository tenantRepository;

  @Transactional
  public PolicyResponse create(PolicyRequest request) {
    if (!tenantRepository.existsById(request.getTenantId())) {
      throw new IllegalArgumentException("Tenant not found with id: " + request.getTenantId());
    }
    PolicyEntity entity = new PolicyEntity();
    entity.setTenantId(request.getTenantId());
    entity.setEndpoint(request.getEndpoint());
    entity.setAlgorithm(request.getAlgorithm());
    entity.setMaxRequests(request.getMaxRequests());
    entity.setWindowSizeMs(request.getWindowSizeMs());
    entity.setActive(true);
    return toResponse(policyRepository.save(entity));
  }

  @Transactional
  public PolicyResponse update(UUID id, PolicyRequest request) {
    PolicyEntity entity = policyRepository.findById(id)
      .orElseThrow(() -> new IllegalArgumentException("Policy not found with id: " + id));
    entity.setAlgorithm(request.getAlgorithm());
    entity.setMaxRequests(request.getMaxRequests());
    entity.setWindowSizeMs(request.getWindowSizeMs());
    entity.setEndpoint(request.getEndpoint());
    return toResponse(policyRepository.save(entity));
  }

  @Transactional(readOnly = true)
  public List<PolicyResponse> getByTenant(UUID tenantId) {
    return policyRepository.findByTenantId(tenantId)
      .stream()
      .map(this::toResponse)
      .toList();
  }

  private PolicyResponse toResponse(PolicyEntity entity) {
    return PolicyResponse.builder()
      .id(entity.getId())
      .tenantId(entity.getTenantId())
      .endpoint(entity.getEndpoint())
      .algorithm(entity.getAlgorithm())
      .maxRequests(entity.getMaxRequests())
      .windowSizeMs(entity.getWindowSizeMs())
      .active(entity.getActive())
      .createdAt(entity.getCreatedAt())
      .updatedAt(entity.getUpdatedAt())
      .version(entity.getVersion())
      .build();
  }
}
