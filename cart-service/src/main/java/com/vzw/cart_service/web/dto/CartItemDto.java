package com.vzw.cart_service.web.dto;

import com.vzw.cart_service.domain.CartItem;




import java.math.BigDecimal;

public class CartItemDto {

    private String sku;
    private String name;
    private BigDecimal price;
    private int quantity;

    // ✅ REQUIRED: no-args constructor
    public CartItemDto() {
    }

    // Optional: all-args constructor
    public CartItemDto(String sku, String name,
                       BigDecimal price, int quantity) {
        this.sku = sku;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    // Static mapper
    public static CartItemDto from(CartItem item) {
        CartItemDto dto = new CartItemDto();
        dto.sku = item.getSku();
        dto.name = item.getProductName();
        dto.price = item.getPrice();
        dto.quantity = item.getQuantity();
        return dto;
    }

    // Getters
    public String getSku() { return sku; }
    public String getName() { return name; }
    public BigDecimal getPrice() { return price; }
    public int getQuantity() { return quantity; }
}
