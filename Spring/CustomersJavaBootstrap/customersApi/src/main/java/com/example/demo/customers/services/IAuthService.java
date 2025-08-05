package com.example.demo.customers.services;

import com.example.demo.customers.entities.User;

public interface IAuthService {
    User login(String email, String password);
}