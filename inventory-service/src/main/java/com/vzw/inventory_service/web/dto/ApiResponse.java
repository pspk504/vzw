package com.vzw.inventory_service.web.dto;



import java.time.Instant;

public class ApiResponse {

    private boolean success;
    private String message;
    private String timestamp;

    public ApiResponse(boolean success, String message) {
        this.success = success;
        this.message = message;
        this.timestamp = Instant.now().toString();
    }

    public boolean isSuccess() {
        return success;
    }

    public String getMessage() {
        return message;
    }

    public String getTimestamp() {
        return timestamp;
    }
}

