package com.vzw.notification_service.service;

import com.vzw.notification_service.domain.NotificationLog;
import com.vzw.notification_service.event.OrderEvent;

public interface NotificationService {
    void processOrderEvent(OrderEvent event);
    void retryNotification(NotificationLog log);
    void retryById(Long id);


}

