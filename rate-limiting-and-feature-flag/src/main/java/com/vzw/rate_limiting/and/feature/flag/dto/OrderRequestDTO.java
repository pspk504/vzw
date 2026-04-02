package com.vzw.rate_limiting.and.feature.flag.dto;

import lombok.Data;

import java.util.List;

@Data
public class OrderRequestDTO {

    private String restaurantId;
    private List<String> items;
    private double amount;
}
