package com.vzw.rate_limiting.and.feature.flag.controller;

import com.vzw.rate_limiting.and.feature.flag.config.RateLimitKeyUtil;
import com.vzw.rate_limiting.and.feature.flag.config.RateLimiterService;
import com.vzw.rate_limiting.and.feature.flag.dto.OrderRequestDTO;
import com.vzw.rate_limiting.and.feature.flag.dto.OrderResponseDTO;
import com.vzw.rate_limiting.and.feature.flag.exception.RateLimitExceededException;
import com.vzw.rate_limiting.and.feature.flag.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;
    private final RateLimiterService rateLimiterService;

    @PostMapping
    public ResponseEntity<OrderResponseDTO> placeOrder(
            @RequestHeader("X-USER-ID") String userId,
            @RequestBody OrderRequestDTO request) {

        // 🔥 Rate Limiting (5 requests/min)
        String key = RateLimitKeyUtil.buildKey(userId, "/orders");

        boolean allowed = rateLimiterService.allow(key, 5, 60);

        if (!allowed) {
            throw new RateLimitExceededException("Too many orders! Please try later.");
        }

        OrderResponseDTO response = orderService.placeOrder(userId, request);

        return ResponseEntity.ok(response);
    }
}