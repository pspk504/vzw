package com.vzw.inventory_service.exception;



import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(BusinessException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String, Object> handleBusiness(BusinessException ex) {
        return Map.of(
                "code", "BUSINESS_ERROR",
                "message", ex.getMessage(),
                "timestamp", Instant.now().toString()
        );
    }
}

