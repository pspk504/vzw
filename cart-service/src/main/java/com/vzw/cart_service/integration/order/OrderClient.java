package com.vzw.cart_service.integration.order;

import com.vzw.cart_service.exception.BusinessException;
import com.vzw.cart_service.web.dto.CartItemDto;
import com.vzw.cart_service.web.dto.OrderResponseDto;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.List;

@Component
public class OrderClient {

    private static final String ORDER_CB = "orderService";
    private static final String ORDER_BASE_URL = "http://localhost:8070";

    private final RestClient restClient;

    public OrderClient(RestClient restClient) {
        this.restClient = restClient;
    }

    /**
     * Create order from cart
     */
    @CircuitBreaker(
            name = ORDER_CB,
            fallbackMethod = "orderFallback"
    )
   /* public void createOrder(String authorizationHeader,
                            List<CartItemDto> items) {

        // 🔑 IMPORTANT: authorizationHeader MUST already contain "Bearer ..."
        restClient.post()
                .uri(ORDER_BASE_URL + "/api/v1/orders")
                .header("Authorization", authorizationHeader) // ✅ FIXED
                .body(new CreateOrderRequest(items))
                .retrieve()
                .toBodilessEntity();
    }*/
    public OrderResponseDto createOrder(
            String authorizationHeader,
            List<CartItemDto> items
    ) {

        return restClient.post()
                .uri(ORDER_BASE_URL + "/api/v1/orders")
                .header("Authorization", authorizationHeader)
                .body(new CreateOrderRequest(items))
                .retrieve()
                .body(OrderResponseDto.class);
    }


    /**
     * Circuit breaker fallback
     */
    public void orderFallback(String authorizationHeader,
                              List<CartItemDto> items,
                              Throwable ex) {

        ex.printStackTrace(); // 👈 TEMPORARY, helps debugging

        throw new BusinessException(
                "Order service temporarily unavailable. Please try again."
        );
    }
}
