package com.vzw.rate_limiting.and.feature.flag.service;

import com.vzw.rate_limiting.and.feature.flag.dto.OrderRequestDTO;
import com.vzw.rate_limiting.and.feature.flag.dto.OrderResponseDTO;
import com.vzw.rate_limiting.and.feature.flag.entity.Order;
import com.vzw.rate_limiting.and.feature.flag.mapper.OrderMapper;
import com.vzw.rate_limiting.and.feature.flag.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository repository;
    private final OrderMapper mapper;

    @Override
    public OrderResponseDTO placeOrder(String userId, OrderRequestDTO request) {

        Order order = mapper.toEntity(request, userId);

        Order saved = repository.save(order);

        return mapper.toResponse(saved);
    }
}
