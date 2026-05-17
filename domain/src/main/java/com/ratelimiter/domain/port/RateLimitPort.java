package com.ratelimiter.domain.port;

import com.ratelimiter.common.dto.RateLimitRequest;
import com.ratelimiter.common.dto.RateLimitResponse;

public interface RateLimitPort {

  /**
   * Execute a rate limit check for the given request.
   * Implementation (in engine/) will run the correct Lua script in Redis.
   */
  RateLimitResponse checkRateLimit(RateLimitRequest request);

  /**
   * Reset all counters for a tenant — useful in tests and admin tooling.
   */
  void resetCounters(String tenantId);
}