package com.vzw.order_service.web.dto;




import com.vzw.order_service.domain.entity_enums.Order;
import lombok.Data;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.stream.Collectors;

@Data
public class OrderResponse {

    private Long orderId;
    private String orderNumber;
    private String status;
    private Instant createdAt;
    private BigDecimal totalAmount;
    private List<OrderItemDto> items;

    public static OrderResponse from(Order order) {
        OrderResponse resp = new OrderResponse();
        resp.orderId = order.getId();
        resp.orderNumber = order.getOrderNumber();
        resp.status = order.getStatus().name();
        resp.createdAt = order.getCreatedAt();
        resp.items = order.getItems().stream().map(i -> {
            OrderItemDto dto = new OrderItemDto();
            dto.setSku(i.getSku());
            dto.setQuantity(i.getQuantity());
            return dto;
        }).collect(Collectors.toList());
        return resp;
    }
}

