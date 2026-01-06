package com.vzw.cart_service.web.dto;



import java.time.Instant;

public class OrderSummaryDto {

    private String orderNumber;
    private String status;
    private Instant createdAt;

    public String getOrderNumber() { return orderNumber; }
    public String getStatus() { return status; }
    public Instant getCreatedAt() { return createdAt; }
}

