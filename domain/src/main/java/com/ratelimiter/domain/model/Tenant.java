package com.ratelimiter.domain.model;

import lombok.Builder;
import lombok.Value;
import java.util.UUID;

@Value
@Builder
public class Tenant {
  UUID id;
  String  name;
  String  email;
  Plan    plan;
  boolean active;
}