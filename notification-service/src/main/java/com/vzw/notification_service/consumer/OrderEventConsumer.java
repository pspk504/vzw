package com.vzw.notification_service.consumer;

import com.vzw.notification_service.event.OrderEvent;
import com.vzw.notification_service.service.NotificationService;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class OrderEventConsumer {

    private final NotificationService service;

    public OrderEventConsumer(NotificationService service) {
        this.service = service;
    }

    @KafkaListener(topics = "order-events")
    public void consume(OrderEvent event) {
        service.processOrderEvent(event);
    }

}

