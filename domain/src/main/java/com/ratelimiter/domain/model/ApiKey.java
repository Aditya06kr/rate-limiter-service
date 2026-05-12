package com.ratelimiter.domain.model;

import lombok.Builder;
import lombok.Value;
import java.time.Instant;

@Value
@Builder
public class ApiKey {
  String  id;
  String  tenantId;
  String  hashedKey;
  String  description;
  boolean active;
  Instant expiresAt;
}