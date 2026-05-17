package com.ratelimiter.domain.port;

import com.ratelimiter.domain.model.Policy;
import java.util.List;
import java.util.Optional;

public interface PolicyStorePort {

  List<Policy> findByTenantId(String tenantId);
  Optional<Policy> findById(String policyId);
  Policy save(Policy policy);
  void delete(String policyId);
}