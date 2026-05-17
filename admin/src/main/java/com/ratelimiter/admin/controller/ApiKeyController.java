package com.ratelimiter.admin.controller;

import com.ratelimiter.admin.service.ApiKeyService;
import com.ratelimiter.common.dto.ApiKeyRequest;
import com.ratelimiter.common.dto.ApiKeyResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/api-keys")
@RequiredArgsConstructor
public class ApiKeyController {

  private final ApiKeyService apiKeyService;

  @PostMapping
  public ResponseEntity<ApiKeyResponse> generate(@Valid @RequestBody ApiKeyRequest request) {
    return ResponseEntity.ok(apiKeyService.generate(request));
  }
}