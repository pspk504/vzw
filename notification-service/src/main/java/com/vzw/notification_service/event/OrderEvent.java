package com.vzw.notification_service.event;

import lombok.Data;

@Data
public class OrderEvent {

    private String eventType;
    private Long orderId;
    private String userEmail;

    // getters & setters
}
