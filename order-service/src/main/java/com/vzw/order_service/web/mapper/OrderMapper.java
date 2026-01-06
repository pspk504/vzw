package com.vzw.order_service.web.mapper;




import com.vzw.order_service.domain.entity_enums.Order;
import com.vzw.order_service.domain.entity_enums.OrderItem;
import com.vzw.order_service.web.dto.OrderItemDto;
import com.vzw.order_service.web.dto.OrderResponse;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
public class OrderMapper {

    public OrderResponse toResponse(Order order) {

        OrderResponse response = new OrderResponse();
        response.setOrderNumber(order.getOrderNumber());
        response.setStatus(order.getStatus().name());
        response.setCreatedAt(order.getCreatedAt());
        response.setTotalAmount(order.getTotalAmount());

        response.setItems(
                order.getItems().stream()
                        .map(this::toItemDto)
                        .collect(Collectors.toList())
        );

        return response;
    }

    private OrderItemDto toItemDto(OrderItem item) {

        OrderItemDto dto = new OrderItemDto();
        dto.setSku(item.getSku());
        dto.setProductName(item.getProductName());
        dto.setPrice(item.getPrice());
        dto.setQuantity(item.getQuantity());

        return dto;
    }
}

