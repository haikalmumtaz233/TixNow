package com.example.serverapp.service;

// ===== Interface

import com.example.serverapp.models.User;
import com.example.serverapp.service.dto.RegisterRequest;
import com.example.serverapp.service.dto.RegisterResponse;

public interface UserService {
    User findByEmail(String email);

    User create(User user, String rawPassword);

    RegisterResponse register(RegisterRequest req);
}
