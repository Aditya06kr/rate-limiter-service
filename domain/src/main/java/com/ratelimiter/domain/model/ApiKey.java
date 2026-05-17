package com.ratelimiter.domain.model;

import lombok.Builder;
import lombok.Value;
import java.time.Instant;
import java.util.UUID;

@Value
@Builder
public class ApiKey {
  String  id;
  UUID tenantId;
  String  hashedKey;
  String  description;
  boolean active;
  Instant expiresAt;
}