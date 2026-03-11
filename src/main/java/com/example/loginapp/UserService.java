package com.example.loginapp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class UserService {

    @Autowired
    UserRepository repo;

    public User login(String username, String password) {
        return repo.findByUsernameAndPassword(username, password);
    }
}