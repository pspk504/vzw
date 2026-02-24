package com.vzw.notification_service.repository;

import com.vzw.notification_service.domain.NotificationLog;
import com.vzw.notification_service.domain.NotificationStatus;
import com.vzw.notification_service.domain.NotificationType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import org.springframework.data.jpa.repository.JpaRepository;

public interface NotificationLogRepository
        extends JpaRepository<NotificationLog, Long> {

    boolean existsByOrderIdAndType(Long orderId, NotificationType type);
    Page<NotificationLog> findByStatus(NotificationStatus status, Pageable pageable);

}

