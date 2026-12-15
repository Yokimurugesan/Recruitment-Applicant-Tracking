package com.day24.notification;

import org.springframework.stereotype.Component;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Component("smsSender")
public class SmsNotificationSender implements NotificationSender {

    public SmsNotificationSender() {
        System.out.println("SmsNotificationSender constructor called");
    }

    @PostConstruct
    public void init() {
        System.out.println("SMS bean initialized");
    }

    @PreDestroy
    public void destroy() {
        System.out.println("SMS bean destroyed");
    }

    @Override
    public void sendNotification(String message) {
        System.out.println("SMS: " + message);
    }
}
