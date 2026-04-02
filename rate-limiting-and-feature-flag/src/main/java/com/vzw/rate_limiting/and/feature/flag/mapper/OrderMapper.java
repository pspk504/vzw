package com.vzw.rate_limiting.and.feature.flag.mapper;

import com.vzw.rate_limiting.and.feature.flag.dto.OrderRequestDTO;
import com.vzw.rate_limiting.and.feature.flag.dto.OrderResponseDTO;
import com.vzw.rate_limiting.and.feature.flag.entity.Order;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class OrderMapper {

    public Order toEntity(OrderRequestDTO dto, String userId) {
        return Order.builder()
                .userId(userId)
                .restaurantId(dto.getRestaurantId())
                .items(dto.getItems())
                .amount(dto.getAmount())
                .createdAt(LocalDateTime.now())
                .build();
    }

    public OrderResponseDTO toResponse(Order order) {
        return OrderResponseDTO.builder()
                .orderId(order.getId())
                .message("Order placed successfully")
                .timestamp(order.getCreatedAt())
                .build();
    }
}
