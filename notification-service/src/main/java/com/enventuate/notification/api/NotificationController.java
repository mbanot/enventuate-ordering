package com.enventuate.notification.api;

import com.enventuate.notification.domain.Notification;
import com.enventuate.notification.repository.NotificationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/notifications")
@RequiredArgsConstructor
public class NotificationController {
    private final NotificationRepository notificationRepository;

    @PostMapping
    public Notification createNotification(@RequestBody Notification notification) {
        notification.setStatus("PENDING");
        return notificationRepository.save(notification);
    }

    @GetMapping("/{orderId}")
    public List<Notification> getByOrderId(@PathVariable Long orderId) {
        return notificationRepository.findByOrderId(orderId);
    }

    @GetMapping
    public List<Notification> getAll() {
        return notificationRepository.findAll();
    }
} 