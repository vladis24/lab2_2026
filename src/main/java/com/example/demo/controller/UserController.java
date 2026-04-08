package com.example.demo.controller;

import com.example.demo.entity.UserProfile;
import com.example.demo.service.UserProfileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserProfileService userService;

    @GetMapping
    public List<UserProfile> getAll() {
        return userService.findAll();
    }

    @GetMapping("/{id}")
    public UserProfile getById(@PathVariable String id) {
        return userService.findById(id);
    }

    @PostMapping
    public UserProfile create(@RequestBody UserProfile user) {
        return userService.save(user);
    }
}