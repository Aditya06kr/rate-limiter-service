package com.ratelimiter.common.dto;

import lombok.Builder;
import lombok.Data;
import java.time.Instant;
import java.util.UUID;

@Data
@Builder
public class PolicyResponse {
  private UUID id;
  private UUID tenantId;
  private String endpoint;
  private String algorithm;
  private Integer maxRequests;
  private Long windowSizeMs;
  private Boolean active;
  private Instant createdAt;
  private Instant updatedAt;
  private Long version;
}