package com.example.textbox.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.textbox.entity.User;
import com.example.textbox.repository.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository repo;

    public User saveUser(User user) {
        User existing = repo.findByEmail(user.getEmail());
        if (existing != null) {
            throw new RuntimeException("Email already exists");
        }
        return repo.save(user);
    }

    public List<User> getAllUsers() {
        return repo.findAll();
    }

    public User getUserByEmail(String email) {
        return repo.findByEmail(email);
    }
}
