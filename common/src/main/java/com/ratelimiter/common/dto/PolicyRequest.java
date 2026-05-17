package com.ratelimiter.common.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.util.UUID;

@Data
public class PolicyRequest {
  @NotNull(message = "Tenant Id is required")
  private UUID tenantId;

  private String endpoint;

  @NotBlank(message = "algorithm is required")
  private String algorithm;

  @NotNull(message = "Max requests limit is required")
  @Positive(message = "Max requests must be greater than zero")
  private Integer maxRequests;

  @NotNull(message = "Window size is required")
  @Positive(message = "Window size must be greater than zero milliseconds")
  private Long windowSizeMs;
}
