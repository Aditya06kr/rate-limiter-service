package com.ratelimiter.common.dto;

import lombok.Builder;
import lombok.Data;
import java.time.Instant;
import java.util.UUID;

@Data
@Builder
public class ApiKeyResponse {
  private UUID id;
  private UUID tenantId;
  private String name;
  private String rawKey;
  private Boolean active;
  private Instant expiresAt;
  private Instant createdAt;
  private Instant updatedAt;
}