package com.vzw.cart_service.web.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class AddCartItemRequest {

    @NotBlank
    private String sku;

    @Min(1)
    private int quantity;
}

