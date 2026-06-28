package com.parking.smartparking.controller;

import com.parking.smartparking.dto.AuthResponse;
import com.parking.smartparking.dto.LoginRequest;
import com.parking.smartparking.dto.RegisterRequest;
import com.parking.smartparking.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/register")
    public AuthResponse register(@RequestBody RegisterRequest request) {
        return authService.register(request);
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest request) {
        return authService.login(request);
    }
}