package com.example.demo;

public interface UserRepository {
    void save(User user);
    User findUser(User user);
}
