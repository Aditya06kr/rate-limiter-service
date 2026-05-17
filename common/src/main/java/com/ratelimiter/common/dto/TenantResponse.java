package com.ratelimiter.common.dto;

import lombok.Builder;
import lombok.Data;
import java.time.Instant;
import java.util.UUID;

@Data
@Builder
public class TenantResponse {
  private UUID id;
  private String name;
  private String email;
  private Boolean active;
  private Instant createdAt;
  private Instant updatedAt;
}
