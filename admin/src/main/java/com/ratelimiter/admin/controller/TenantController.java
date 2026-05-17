package com.ratelimiter.admin.controller;

import com.ratelimiter.admin.service.TenantService;
import com.ratelimiter.common.dto.TenantRequest;
import com.ratelimiter.common.dto.TenantResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.UUID;

@RestController
@RequestMapping("/admin/tenants")
@RequiredArgsConstructor
public class TenantController {

  private final TenantService tenantService;

  @PostMapping
  public ResponseEntity<TenantResponse> create(@Valid @RequestBody TenantRequest request) {
    TenantResponse response = tenantService.create(request);
    return ResponseEntity
      .created(URI.create("/admin/tenants/" + response.getId()))
      .body(response);
  }

  @GetMapping("/{id}")
  public ResponseEntity<TenantResponse> getById(@PathVariable UUID id) {
    return ResponseEntity.ok(tenantService.getById(id));
  }
}