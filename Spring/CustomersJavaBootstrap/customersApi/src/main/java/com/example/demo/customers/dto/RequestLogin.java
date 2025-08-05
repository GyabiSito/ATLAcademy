package com.example.demo.customers.dto;

import lombok.Data;

@Data
public class RequestLogin {
    private String email;
    private String password;
}