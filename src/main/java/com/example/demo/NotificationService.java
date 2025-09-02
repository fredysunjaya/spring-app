package com.example.demo;

public interface NotificationService {
    void send(String message);

    default void send(String message, String recipientEmail) {}
    
} 
