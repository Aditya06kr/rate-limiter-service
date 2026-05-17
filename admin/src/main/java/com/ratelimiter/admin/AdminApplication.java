package com.ratelimiter.admin;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@ComponentScan(basePackages = {
  "com.ratelimiter.admin",
  "com.ratelimiter.persistence",
  "com.ratelimiter.common"
})
@EnableJpaRepositories(basePackages = {"com.ratelimiter.persistence.repository"})
@EntityScan(basePackages = {"com.ratelimiter.persistence.entity"})
public class AdminApplication {

  public static void main(String[] args) {
    SpringApplication.run(AdminApplication.class, args);
  }
}