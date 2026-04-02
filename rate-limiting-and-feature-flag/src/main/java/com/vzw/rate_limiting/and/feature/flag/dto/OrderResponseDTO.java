package com.vzw.rate_limiting.and.feature.flag.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class OrderResponseDTO {

    private Long orderId;
    private String message;
    private LocalDateTime timestamp;
}
