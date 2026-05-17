package com.ratelimiter.common.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.net.URI;

@RestControllerAdvice
public class GlobalExceptionHandler {

  // Validation errors — @Valid failed
  @ExceptionHandler(MethodArgumentNotValidException.class)
  public ProblemDetail handleValidation(MethodArgumentNotValidException ex) {
    ProblemDetail pd = ProblemDetail.forStatus(HttpStatus.BAD_REQUEST);
    pd.setType(URI.create("about:validation-error"));
    pd.setTitle("Validation Failed");
    pd.setDetail(ex.getBindingResult().getFieldErrors().stream()
      .map(e -> e.getField() + ": " + e.getDefaultMessage())
      .reduce("", (a, b) -> a + "; " + b));
    return pd;
  }

  // Business logic errors — tenant not found, duplicate email, etc.
  @ExceptionHandler(IllegalArgumentException.class)
  public ProblemDetail handleIllegalArgument(IllegalArgumentException ex) {
    ProblemDetail pd = ProblemDetail.forStatus(HttpStatus.BAD_REQUEST);
    pd.setType(URI.create("about:bad-request"));
    pd.setTitle("Bad Request");
    pd.setDetail(ex.getMessage());
    return pd;
  }

  // Optimistic lock — two users updated same policy simultaneously
  @ExceptionHandler(ObjectOptimisticLockingFailureException.class)
  public ProblemDetail handleOptimisticLock(ObjectOptimisticLockingFailureException ex) {
    ProblemDetail pd = ProblemDetail.forStatus(HttpStatus.CONFLICT);
    pd.setType(URI.create("about:conflict"));
    pd.setTitle("Conflict");
    pd.setDetail("This record was modified by another request. Please fetch the latest version and retry.");
    return pd;
  }
}