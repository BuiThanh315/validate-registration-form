package com.codegym.service;

import com.codegym.model.User;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {
    @Override
    public void save(User user) {
        // Mock save user to database
        System.out.println("User saved successfully: " 
            + user.getFirstName() + " " 
            + user.getLastName() + ", Email: " 
            + user.getEmail());
    }
}
