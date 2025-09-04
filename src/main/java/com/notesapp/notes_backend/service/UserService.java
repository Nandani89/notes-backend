package com.notesapp.notes_backend.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.notesapp.notes_backend.model.User;
import com.notesapp.notes_backend.repository.UserRepository;

@Service
public class UserService {
    
    @Autowired
    private UserRepository userRepository;
    
    public User createDefaultUser() {
        // Create a default user for demo purposes
        User defaultUser = new User("demo", "demo@example.com", "password");
        return userRepository.save(defaultUser);
    }
    
    public User getOrCreateDefaultUser() {
        return userRepository.findById(1L)
            .orElseGet(() -> createDefaultUser());
    }
}