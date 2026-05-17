package com.ratelimiter.persistence.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;
import java.util.UUID;

@Entity
@Getter
@Setter
@Table(name = "api_keys")
public class ApiKeyEntity extends BaseEntity {

  @Column(name = "tenant_id", nullable = false)
  private UUID tenantId;

  @Column(name = "key_hash", nullable = false, unique = true)
  private String keyHash;

  @Column(name = "name", nullable = false)
  private String name;

  @Column(name = "active", nullable = false)
  private Boolean active;

  @Column(name = "expires_at")
  private Instant expiresAt;
}