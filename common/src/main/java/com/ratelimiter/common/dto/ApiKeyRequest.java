package com.ratelimiter.common.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.time.Instant;
import java.util.UUID;

@Data
public class ApiKeyRequest {
  @NotNull(message = "Tenant Id is required")
  private UUID tenantId;

  @NotBlank(message = "Name is required")
  private String name;

  private Instant expiresAt;
}