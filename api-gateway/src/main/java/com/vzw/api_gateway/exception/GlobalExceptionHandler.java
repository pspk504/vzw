package com.vzw.api_gateway.exception;



import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public ResponseEntity<?> handle(Exception ex) {

        return ResponseEntity.internalServerError().body(
                Map.of(
                        "code", "GATEWAY_ERROR",
                        "message", ex.getMessage(),
                        "timestamp", Instant.now().toString()
                )
        );
    }
}
