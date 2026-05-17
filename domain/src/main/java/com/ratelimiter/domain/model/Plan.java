package com.ratelimiter.domain.model;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum Plan {

  FREE(100,60_000),
  PRO(1_000,60_000),
  ENTERPRISE(50_000,60_000);

  private final long defaultMaxRequests;
  private final long defaultWindowMs;
}