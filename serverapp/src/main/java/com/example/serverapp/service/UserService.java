package com.example.serverapp.service;

import com.example.serverapp.models.User;

import java.util.List;

public interface UserService {

    List<User> getAll();

    User register(String name, String email, String rawPassword); // always ROLE_USER

    boolean verifyLogin(String email, String rawPassword);

    User findByEmail(String email);
}
