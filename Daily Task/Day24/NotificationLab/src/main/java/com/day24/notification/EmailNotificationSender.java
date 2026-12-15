package com.day24.notification;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Component("emailSender")
@Primary
public class EmailNotificationSender implements NotificationSender {

    public EmailNotificationSender() {
        System.out.println("EmailNotificationSender constructor called");
    }

    @PostConstruct
    public void init() {
        System.out.println("Email bean initialized");
    }

    @PreDestroy
    public void destroy() {
        System.out.println("Email bean destroyed");
    }

    @Override
    public void sendNotification(String message) {
        System.out.println("EMAIL: " + message);
    }
}
