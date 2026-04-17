package com.example.demo.service;

import com.example.demo.entity.User;
import com.example.demo.repository.UserProfileRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UserProfileService {

    @Autowired
    private UserProfileRepository userRepository;

    public List<User> findAll() { // Змінено на List<User>
        return userRepository.findAll();
    }

    public User findById(String id) { // Змінено на User
        return userRepository.findById(id).orElse(null);
    }

    public User save(User user) { // Змінено на User
        return userRepository.save(user);
    }
}