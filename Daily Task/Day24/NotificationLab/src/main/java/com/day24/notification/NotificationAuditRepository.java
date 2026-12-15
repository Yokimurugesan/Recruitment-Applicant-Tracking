package com.day24.notification;

import org.springframework.stereotype.Repository;

@Repository
public class NotificationAuditRepository {

    public void saveLog(String message) {
        System.out.println("AUDIT LOG SAVED: " + message);
    }
}
