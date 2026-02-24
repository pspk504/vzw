package com.vzw.notification_service.service.impl;

import com.vzw.notification_service.domain.NotificationLog;
import com.vzw.notification_service.domain.NotificationStatus;
import com.vzw.notification_service.domain.NotificationType;
import com.vzw.notification_service.event.OrderEvent;
import com.vzw.notification_service.repository.NotificationLogRepository;
import com.vzw.notification_service.service.EmailProvider;
import com.vzw.notification_service.service.NotificationService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class NotificationServiceImpl implements NotificationService {

    private final NotificationLogRepository repo;
    private final EmailProvider emailProvider;

    public NotificationServiceImpl(NotificationLogRepository repo,
                                   EmailProvider emailProvider) {
        this.repo = repo;
        this.emailProvider = emailProvider;
    }

    /**
     * Process incoming Order Event from Kafka
     */
    @Override
    public void processOrderEvent(OrderEvent event) {

        NotificationType type =
                NotificationType.valueOf(event.getEventType());

        // ✅ Idempotency — avoid duplicate notifications
        if (repo.existsByOrderIdAndType(event.getOrderId(), type)) {
            return;
        }

        NotificationLog log = new NotificationLog();
        log.setOrderId(event.getOrderId());
        log.setUserEmail(event.getUserEmail());
        log.setType(type);
        log.setStatus(NotificationStatus.PENDING);

        repo.save(log);

        try {

            emailProvider.send(
                    event.getUserEmail(),
                    "Order Update",
                    "Order " + event.getOrderId()
                            + " status: " + event.getEventType()
            );

            log.setStatus(NotificationStatus.SENT);

        } catch (Exception ex) {

            log.setStatus(NotificationStatus.FAILED);
            log.setErrorMessage(ex.getMessage());
        }

        repo.save(log);
    }

    /**
     * Retry sending a failed notification
     */
    @Override
    public void retryNotification(NotificationLog log) {

        try {

            emailProvider.send(
                    log.getUserEmail(),
                    "Order Update",
                    "Order " + log.getOrderId()
                            + " status: " + log.getType()
            );

            log.setStatus(NotificationStatus.SENT);
            log.setErrorMessage(null);

        } catch (Exception ex) {

            log.setStatus(NotificationStatus.FAILED);
            log.setErrorMessage(ex.getMessage());
        }

        repo.save(log);
    }

    /**
     * Retry by Notification ID (Admin use-case)
     */
    @Override
    public void retryById(Long id) {

        NotificationLog log = repo.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Notification not found"));

        retryNotification(log);
    }
}
