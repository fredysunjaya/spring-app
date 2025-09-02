package com.example.demo;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;

@Service("email")
@Primary
public class EmailNotificationService implements NotificationService {
    @Value("${email.hostUrl}")
    private String hostUrl;

    @Value("${email.port}")
    private int port;

    @Override
    public void send(String message) {
        System.out.println("Email Message");
        System.out.println(message);
    }

    @Override
    public void send(String message, String recipientEmail) {
        System.out.println("Host: " + hostUrl);
        System.out.println("Port: " + port);
        System.out.println(recipientEmail);
        System.out.println(message);
    }
}
