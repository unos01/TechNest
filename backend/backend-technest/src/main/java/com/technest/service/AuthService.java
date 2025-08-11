package com.technest.service;

import org.springframework.http.ResponseEntity;

import com.technest.dto.LoginDto;
import com.technest.dto.RegisterDto;

public interface AuthService {
    ResponseEntity<?> register(RegisterDto registerDto);
    ResponseEntity<?> login(LoginDto loginDto);
}
