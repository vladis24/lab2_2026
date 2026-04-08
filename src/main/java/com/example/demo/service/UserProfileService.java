package com.example.demo.service;

import com.example.demo.entity.UserProfile;
import com.example.demo.repository.UserProfileRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UserProfileService {

    @Autowired
    private UserProfileRepository userRepository;

    public List<UserProfile> findAll() {
        return userRepository.findAll();
    }

    public UserProfile findById(String id) {
        return userRepository.findById(id).orElse(null);
    }

    public UserProfile save(UserProfile user) {
        // Тепер тут ТАКА Ж назва, як і зверху
        return userRepository.save(user);
    }
}