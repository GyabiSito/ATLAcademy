package com.example.demo.customers.controllers;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.customers.dto.RequestLogin;
import com.example.demo.customers.entities.User;
import com.example.demo.customers.services.AuthService;
import com.example.demo.customers.utils.JwtUtil;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins="*")
public class AuthController {

    @Autowired
    private AuthService service;

    @CrossOrigin(origins="*")
    @PostMapping("/auth/login")
    public String login(@RequestBody RequestLogin request) {
        String email = request.getEmail();
        String password = request.getPassword();
        User user = service.login(email, password);
        String token = JwtUtil.generateToken(user);
        return token;
    }
    
}
