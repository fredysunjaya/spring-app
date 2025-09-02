package com.example.demo;

import org.springframework.stereotype.Service;

@Service
public class UserService {
    private UserRepository userRepository;
    private NotificationService notificationService;

    public UserService(InMemoryUserRepository userRepository, EmailNotificationService notificationService) {
        this.userRepository = userRepository;
        this.notificationService = notificationService;
    }

    public void registerUser(User user) {
        if (userRepository.findUser(user) == null) {
            userRepository.save(user);
            notificationService.send("You are registered", user.getName());
        }
        else
            System.out.println("User is already registered");
    }
}
