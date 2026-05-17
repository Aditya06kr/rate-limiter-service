package com.ratelimiter.persistence.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "plans")
public class PlanEntity extends BaseEntity {

  @Column(name = "name", nullable = false, unique = true)
  private String name;

  @Column(name = "max_requests", nullable = false)
  private Integer maxRequests;

  @Column(name = "window_size_ms", nullable = false)
  private Long windowSizeMs;

  @Column(name = "description", length = 500)
  private String description;
}
