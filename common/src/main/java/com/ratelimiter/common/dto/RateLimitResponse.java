package com.ratelimiter.common.dto;

import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class RateLimitResponse {

  boolean allowed;
  long remainingRequests;
  long limit;
  long resetAfterMs;
  String algorithm;
}