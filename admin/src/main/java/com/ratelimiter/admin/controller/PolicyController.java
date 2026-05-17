package com.ratelimiter.admin.controller;

import com.ratelimiter.admin.service.PolicyService;
import com.ratelimiter.common.dto.PolicyRequest;
import com.ratelimiter.common.dto.PolicyResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/admin/policies")
@RequiredArgsConstructor
public class PolicyController {

  private final PolicyService policyService;

  @PostMapping
  public ResponseEntity<PolicyResponse> create(@Valid @RequestBody PolicyRequest request) {
    PolicyResponse response = policyService.create(request);
    return ResponseEntity
      .created(URI.create("/admin/policies/" + response.getId()))
      .body(response);
  }

  @PutMapping("/{id}")
  public ResponseEntity<PolicyResponse> update(@PathVariable UUID id,
                                               @Valid @RequestBody PolicyRequest request) {
    return ResponseEntity.ok(policyService.update(id, request));
  }

  @GetMapping
  public ResponseEntity<List<PolicyResponse>> getByTenant(@RequestParam UUID tenantId) {
    return ResponseEntity.ok(policyService.getByTenant(tenantId));
  }
}