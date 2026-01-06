package com.vzw.cart_service.service;

import com.vzw.cart_service.web.dto.AddCartItemRequest;
import com.vzw.cart_service.web.dto.CartResponse;
import com.vzw.cart_service.web.dto.OrderResponseDto;

public interface CartService {
    CartResponse addItem(String userEmail, AddCartItemRequest request);
    CartResponse viewCart(String userEmail);




    CartResponse updateQuantity(String userEmail, String sku, int qty);

    CartResponse removeItem(String userEmail, String sku);



    //void checkout(String userEmail, String token);
    OrderResponseDto checkout(String userEmail, String authorizationHeader);

}

