package com.vzw.order_service.service;

import com.vzw.order_service.web.dto.CreateOrderRequest;
import com.vzw.order_service.web.dto.OrderResponse;

import java.util.List;

public interface OrderService {

    OrderResponse create(String userEmail, CreateOrderRequest req);

    OrderResponse confirm(Long orderId);

    OrderResponse cancel(Long orderId);

    List<OrderResponse> getOrdersByUser(String userEmail);
}
