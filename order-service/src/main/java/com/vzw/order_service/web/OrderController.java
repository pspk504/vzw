package com.vzw.order_service.web;

import com.vzw.order_service.service.OrderService;
import com.vzw.order_service.web.dto.CreateOrderRequest;
import com.vzw.order_service.web.dto.OrderResponse;
import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/orders")
public class OrderController {

    private final OrderService service;

    public OrderController(OrderService service) {
        this.service = service;
    }

    @PostMapping
    public OrderResponse create(@Valid @RequestBody CreateOrderRequest req) {

        Authentication auth =
                SecurityContextHolder.getContext().getAuthentication();

        String userEmail = auth.getName();

        return service.create(userEmail, req);
    }

    @PostMapping("/{id}/confirm")
    public OrderResponse confirm(@PathVariable Long id) {
        return service.confirm(id);
    }

    @PostMapping("/{id}/cancel")
    public OrderResponse cancel(@PathVariable Long id) {
        return service.cancel(id);
    }

    @GetMapping("/me")
    public List<OrderResponse> myOrders() {

        Authentication auth =
                SecurityContextHolder.getContext().getAuthentication();

        String userEmail = auth.getName();

        return service.getOrdersByUser(userEmail);
    }
}
