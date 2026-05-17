package com.ratelimiter.persistence.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Entity
@Getter
@Setter
@Table(name = "policies")
public class PolicyEntity extends BaseEntity{

  @Column(name = "tenant_id", nullable = false)
  private UUID tenantId;

  @Column(name = "endpoint", length = 500)
  private String endpoint;

  @Column(name = "algorithm", nullable = false, length = 500)
  private String algorithm;

  @Column(name = "max_requests", nullable = false)
  private Integer maxRequests;

  @Column(name = "window_size_ms", nullable = false)
  private Long windowSizeMs;

  @Column(name = "active", nullable = false)
  private Boolean active;

  @Version
  @Column(name = "version")
  private Long version;
}
