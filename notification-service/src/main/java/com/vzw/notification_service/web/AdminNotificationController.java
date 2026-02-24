package com.vzw.notification_service.web;




import com.vzw.notification_service.domain.NotificationLog;
import com.vzw.notification_service.domain.NotificationStatus;
import com.vzw.notification_service.repository.NotificationLogRepository;
import com.vzw.notification_service.service.NotificationService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/admin/notifications")
public class AdminNotificationController {

    private final NotificationLogRepository repository;
    private final NotificationService service;

    public AdminNotificationController(NotificationLogRepository repository,
                                       NotificationService service) {
        this.repository = repository;
        this.service = service;
    }

    /**
     * Get all notification logs (paginated)
     */
    @GetMapping
    public Page<NotificationLog> getAll(Pageable pageable) {
        return repository.findAll(pageable);
    }

    /**
     * Get failed notifications only
     */
    @GetMapping("/failed")
    public Page<NotificationLog> getFailed(Pageable pageable) {
        return repository.findByStatus(NotificationStatus.FAILED, pageable);
    }

    /**
     * Retry failed notification manually
     */
    @PostMapping("/{id}/retry")
    public String retryNotification(@PathVariable Long id) {

        NotificationLog log = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Notification not found"));

        if (log.getStatus() != NotificationStatus.FAILED) {
            return "Only FAILED notifications can be retried.";
        }

        service.retryNotification(log);

        return "Retry triggered successfully.";
    }
}

