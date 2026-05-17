package com.ratelimiter.common.constants;

public final class KafkaTopics {

  private KafkaTopics() {}

  public static final String RATE_CHECKED  = "rate.checked";
  public static final String RATE_THROTTLED = "rate.throttled";
  public static final String RATE_DLQ       = "rate.dlq";
}