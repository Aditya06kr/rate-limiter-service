package com.ratelimiter.domain.model;

import lombok.Builder;
import lombok.Value;
import java.util.UUID;

@Value
@Builder
public class Policy {
  String    id;
  UUID tenantId;
  String    endpoint;
  Algorithm algorithm;
  long      maxRequests;
  long      windowMs;
  boolean   active;

  public enum Algorithm {
    TOKEN_BUCKET, SLIDING_WINDOW, FIXED_WINDOW
  }
}