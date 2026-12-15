package com.day24.notification;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {

    private final NotificationSender sender;

    public NotificationService(
            @Qualifier("smsSender") NotificationSender sender) {
        this.sender = sender;
        System.out.println("NotificationService created using constructor injection");
    }

    public void notifyUser(String message) {
        sender.sendNotification(message);
    }
}
