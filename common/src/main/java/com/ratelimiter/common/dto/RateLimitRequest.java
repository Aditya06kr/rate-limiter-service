package com.ratelimiter.common.dto;

import lombok.Builder;
import lombok.Value;
import jakarta.validation.constraints.NotBlank;

@Value
@Builder
public class RateLimitRequest {

  @NotBlank(message = "API Key is required for authentication")
  String apiKey;
  @NotBlank(message = "Tenant ID is required to route the request")
  String tenantId;
  String endpoint;
  String clientIp;
  String httpMethod;
}