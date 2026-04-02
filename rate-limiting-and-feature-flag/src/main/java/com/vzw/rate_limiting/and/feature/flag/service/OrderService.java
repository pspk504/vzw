package com.vzw.rate_limiting.and.feature.flag.service;

import com.vzw.rate_limiting.and.feature.flag.dto.OrderRequestDTO;
import com.vzw.rate_limiting.and.feature.flag.dto.OrderResponseDTO;

public interface OrderService {
    OrderResponseDTO placeOrder(String userId, OrderRequestDTO request);
}
