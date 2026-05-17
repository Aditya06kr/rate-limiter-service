package com.ratelimiter.security;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@Service
@RequiredArgsConstructor
public class ApiKeyHashingService {
  private final BCryptPasswordEncoder encoder;

  public String hash(String rawKey) {
    return encoder.encode(rawKey);
  }

  public boolean matches(String raw, String hashed) {
    return encoder.matches(raw, hashed);
  }
}