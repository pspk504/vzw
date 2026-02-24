package com.vzw.notification_service.service;

public interface EmailProvider {
    void send(String to, String subject, String body);
}

