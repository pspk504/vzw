package com.vzw.api_gateway.config;



import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GatewayRoutesConfig {

    @Bean
    public RouteLocator routes(RouteLocatorBuilder builder) {

        return builder.routes()

                // User & Auth Service
                .route("auth-service", r -> r
                        .path("/api/v1/auth/**")
                        .uri("http://localhost:8081"))

                // Catalog Service
                .route("catalog-service", r -> r
                        .path("/api/v1/products/**", "/api/v1/categories/**")
                        .uri("http://localhost:8082"))

                // Cart Service
                .route("cart-service", r -> r
                        .path("/api/v1/cart/**")
                        .uri("http://localhost:8088"))

                // Order Service
                .route("order-service", r -> r
                        .path("/api/v1/orders/**")
                        .uri("http://localhost:8070"))

                // Inventory Service
                .route("inventory-service", r -> r
                        .path("/api/v1/inventory/**")
                        .uri("http://localhost:8083"))

                .build();
    }
}

