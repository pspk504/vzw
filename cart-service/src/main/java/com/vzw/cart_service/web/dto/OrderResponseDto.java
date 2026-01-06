package com.vzw.cart_service.web.dto;



public class OrderResponseDto {

    private Long id;
    private String orderNumber;
    private String status;

    public Long getId() {
        return id;
    }

    public String getOrderNumber() {
        return orderNumber;
    }

    public String getStatus() {
        return status;
    }
}

