package com.ratelimiter.common.constants;

public final class RedisKeyPrefixes {

  private RedisKeyPrefixes() {}

  public static final String TOKEN_BUCKET  = "rl:tb:";
  public static final String SLIDING_WINDOW = "rl:sw:";
  public static final String FIXED_WINDOW   = "rl:fw:";
  public static final String POLICY_CACHE   = "cache:policy:";
  public static final String API_KEY_CACHE   = "cache:apikey:";
}