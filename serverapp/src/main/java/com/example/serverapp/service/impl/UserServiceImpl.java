package com.example.serverapp.service.impl;

import com.example.serverapp.models.User;
import com.example.serverapp.repository.UserRepository;
import com.example.serverapp.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class UserServiceImpl implements UserService {

    private final UserRepository userRepo;
    private final BCryptPasswordEncoder passwordEncoder;

    @Override
    public List<User> getAll() {
        return userRepo.findAll();
    }

    @Override
    public User register(String name, String email, String rawPassword) {
        userRepo.findByUserEmail(email).ifPresent(u -> {
            throw new IllegalStateException("Email already registered");
        });
        User user = User.builder()
                .userName(name)
                .userEmail(email)
                .userPassword(passwordEncoder.encode(rawPassword))
                .userRole("ROLE_USER") // default USER
                .build();
        return userRepo.save(user);
    }

    @Override
    @Transactional(readOnly = true)
    public boolean verifyLogin(String email, String rawPassword) {
        return userRepo.findByUserEmail(email)
                .map(u -> passwordEncoder.matches(rawPassword, u.getUserPassword()))
                .orElse(false);
    }

    @Override
    @Transactional(readOnly = true)
    public User findByEmail(String email) {
        return userRepo.findByUserEmail(email).orElse(null);
    }
}
