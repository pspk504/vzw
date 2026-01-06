package com.vzw.order_service.service;

import com.vzw.order_service.domain.entity_enums.Order;
import com.vzw.order_service.domain.entity_enums.OrderItem;
import com.vzw.order_service.domain.entity_enums.OrderStatus;
import com.vzw.order_service.exception.BusinessException;
import com.vzw.order_service.integration.inventory.InventoryClient;
import com.vzw.order_service.repository.OrderRepository;
import com.vzw.order_service.web.dto.CreateOrderRequest;
import com.vzw.order_service.web.dto.OrderResponse;
import com.vzw.order_service.web.mapper.OrderMapper;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Service
@Transactional
public class OrderServiceImpl implements OrderService {

    private final OrderRepository repo;
    private final InventoryClient inventory;

    private final OrderMapper orderMapper;

    public OrderServiceImpl(OrderRepository repo, InventoryClient inventory,
                            OrderMapper orderMapper) {
        this.repo = repo;
        this.inventory = inventory;
        this.orderMapper = orderMapper;
    }



   /* @Override
    public OrderResponse create(CreateOrderRequest request,  HttpServletRequest httpRequest) {
        // 🔐 Extract user identity from JWT
        String userEmail =
                (String) httpRequest.getAttribute("userEmail");

        Order order = new Order();
        order.setUserEmail(userEmail);
        order.setOrderNumber(UUID.randomUUID().toString());

        List<OrderItem> items = request.getItems().stream().map(i -> {
            OrderItem oi = new OrderItem();
            oi.setSku(i.getSku());
            oi.setQuantity(i.getQuantity());
            oi.setOrder(order);
            return oi;
        }).toList();

        order.setItems(items);
        repo.save(order);

        for (OrderItem item : items) {
            if (!inventory.reserve(order.getOrderNumber(), item.getSku(), item.getQuantity())) {
                throw new BusinessException("Insufficient stock for SKU " + item.getSku());
            }
        }

        order.setStatus(OrderStatus.RESERVED);
        return OrderResponse.from(order);
    }*/
   @Override
   public OrderResponse create(String userEmail, CreateOrderRequest req) {

       Order order = new Order();
       order.setUserEmail(userEmail);
       order.setStatus(OrderStatus.CREATED);

       List<OrderItem> items = req.getItems().stream()
               .map(dto -> {
                   OrderItem item = new OrderItem();
                   item.setSku(dto.getSku());
                   item.setProductName(dto.getProductName());
                   item.setPrice(dto.getPrice());
                   item.setQuantity(dto.getQuantity());
                   item.setOrder(order);
                   return item;
               })
               .toList();

       order.setItems(items);

       BigDecimal total = items.stream()
               .map(i -> i.getPrice()
                       .multiply(BigDecimal.valueOf(i.getQuantity())))
               .reduce(BigDecimal.ZERO, BigDecimal::add);

       order.setTotalAmount(total);

       Order saved = repo.save(order);

       return orderMapper.toResponse(saved);
   }


    @Override
    public OrderResponse confirm(Long id) {
        Order order = repo.findById(id).orElseThrow(() -> new BusinessException("Order not found"));
        order.getItems().forEach(i ->
                inventory.commit(order.getOrderNumber(), i.getSku(), i.getQuantity()));
        order.setStatus(OrderStatus.CONFIRMED);
        return OrderResponse.from(order);
    }

    @Override
    public OrderResponse cancel(Long id) {
        Order order = repo.findById(id).orElseThrow(() -> new BusinessException("Order not found"));
        order.getItems().forEach(i ->
                inventory.release(order.getOrderNumber(), i.getSku(), i.getQuantity()));
        order.setStatus(OrderStatus.CANCELLED);
        return OrderResponse.from(order);
    }

    @Override
    public List<OrderResponse> getOrdersByUser(String userEmail) {
        return repo.findByUserEmailOrderByCreatedAtDesc(userEmail)
                .stream()
                .map(orderMapper::toResponse)
                .toList();
    }

}

