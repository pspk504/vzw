package com.vzw.Product_Catalog_Service.exception;


import lombok.Data;

import java.time.Instant;
import java.util.Map;
@Data
public class ErrorResponse {

    private String code;
    private String message;
    private Instant timestamp;
    private Map<String, String> details;

    public ErrorResponse(String code, String message, Instant timestamp) {
        this(code, message, timestamp, null);
    }

    public ErrorResponse(String code,
                         String message,
                         Instant timestamp,
                         Map<String, String> details) {
        this.code = code;
        this.message = message;
        this.timestamp = timestamp;
        this.details = details;
    }

    public ErrorResponse(String validationError, String validationFailed, String string, Map<String, String> details) {
    }

    // getters/setters
}

