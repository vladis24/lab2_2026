package com.example.demo.controller;

import com.example.demo.entity.User; // Має бути ТВОЯ сутність
import com.example.demo.service.UserProfileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserProfileService userService;

    @PreAuthorize("hasRole('ADMIN')") // ПЕРЕВІР: тут має бути 'ADMIN', а не 'ROLE_ADMIN'
    @GetMapping
    public List<User> getAll() {
        return userService.findAll();
    }

    @GetMapping("/{id}")
    public User getById(@PathVariable String id) {
        return userService.findById(id);
    }

    @PostMapping
    public User create(@RequestBody User user) {
        return userService.save(user);
    }
}