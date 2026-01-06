package com.vzw.order_service.web.dto;



import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class OrderItemDto {

    @NotBlank
    private String sku;

    @Min(1)
    private Long quantity;
    private String productName;

    private BigDecimal price;
}

