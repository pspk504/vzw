package com.vzw.cart_service.web.dto;



import jakarta.validation.constraints.Min;

public class UpdateQuantityRequest {

    @Min(1)
    private int quantity;

    public int getQuantity() {
        return quantity;
    }
}

