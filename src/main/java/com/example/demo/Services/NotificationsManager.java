package com.example.demo.Services;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class NotificationsManager {
    private final NotificationService notificationService;

    public NotificationsManager(@Qualifier("SMS") NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    public void sendNotification(String message) {
        this.notificationService.send(message);
    }


}
