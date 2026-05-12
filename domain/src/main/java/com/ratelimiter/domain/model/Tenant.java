package com.ratelimiter.domain.model;

import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class Tenant {
  String  id;
  String  name;
  String  email;
  Plan    plan;
  boolean active;
}