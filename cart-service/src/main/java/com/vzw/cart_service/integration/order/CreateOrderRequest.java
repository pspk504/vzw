package com.vzw.cart_service.integration.order;





import com.vzw.cart_service.web.dto.CartItemDto;

import java.util.List;

public class CreateOrderRequest {

    private List<CartItemDto> items;

    public CreateOrderRequest(List<CartItemDto> items) {
        this.items = items;
    }

    public List<CartItemDto> getItems() {
        return items;
    }
}

