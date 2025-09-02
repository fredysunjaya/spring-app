package com.example.demo;

import java.util.HashMap;

import org.springframework.stereotype.Service;

@Service
public class InMemoryUserRepository implements UserRepository {
    private HashMap<String, User> userDB = new HashMap<>();

    @Override
    public void save(User user) {
        userDB.put(user.getEmail(), user);
        System.out.println("User Saved");
    }    

    public User findUser(User user) {
        User userTemp = userDB.get(user.getEmail());
        if(userTemp != null) {
            return userTemp;
        } 

        return null;
    }
}
