package com.project.portal.controller;

import com.project.portal.model.User;
import com.project.portal.service.UserService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin
public class AuthController {

    @Autowired
    private UserService service;

    @PostMapping("/register")
    public User register(@RequestBody User user) {

        return service.register(user);
    }

    @PostMapping("/login")
    public User login(@RequestBody User user) {

        return service.login(user.getEmail(), user.getPassword());
    }
}