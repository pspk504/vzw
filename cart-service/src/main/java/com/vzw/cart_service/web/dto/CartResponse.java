package com.vzw.cart_service.web.dto;

import com.vzw.cart_service.domain.Cart;
import com.vzw.cart_service.domain.CartItem;

import java.math.BigDecimal;
import java.util.List;

public class CartResponse {

    private String userEmail;
    private List<CartItemDto> items;
    private BigDecimal totalAmount;

    // ✅ REQUIRED: no-args constructor
    public CartResponse() {
    }

    // Optional all-args constructor
    public CartResponse(String userEmail,
                        List<CartItemDto> items,
                        BigDecimal totalAmount) {
        this.userEmail = userEmail;
        this.items = items;
        this.totalAmount = totalAmount;
    }

    // Static factory method
    public static CartResponse from(Cart cart, List<CartItem> items) {

        CartResponse res = new CartResponse();
        res.userEmail = cart.getUserEmail();
        res.items = items.stream()
                .map(CartItemDto::from)
                .toList();
        res.totalAmount = items.stream()
                .map(i -> i.getPrice().multiply(
                        BigDecimal.valueOf(i.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return res;
    }

    // Getters
    public String getUserEmail() { return userEmail; }
    public List<CartItemDto> getItems() { return items; }
    public BigDecimal getTotalAmount() { return totalAmount; }
}


