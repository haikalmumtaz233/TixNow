package com.example.serverapp.service.impl;

// ===== Implementation

import com.example.serverapp.common.exception.NotFoundException;
import com.example.serverapp.models.User;
import com.example.serverapp.repository.UserRepository;
import com.example.serverapp.service.UserService;
import com.example.serverapp.service.dto.RegisterRequest;
import com.example.serverapp.service.dto.RegisterResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    @Override
    public User findByEmail(String email) {
        return userRepository.findByUserEmail(email).orElseThrow(() -> new NotFoundException("User not found"));
    }

    @Override
    @Transactional
    public User create(User user, String rawPassword) {
        user.setUserPassword(passwordEncoder.encode(rawPassword));
        return userRepository.save(user);
    }

    @Override
    @Transactional
    public RegisterResponse register(RegisterRequest req) {
        User u = new User();
        u.setUserName(req.getUserName());
        u.setUserEmail(req.getUserEmail());
        u.setUserRole("USER");
        User saved = create(u, req.getPassword());
        return new RegisterResponse(saved.getUserId(), saved.getUserName(), saved.getUserEmail(), saved.getUserRole());
    }
}
