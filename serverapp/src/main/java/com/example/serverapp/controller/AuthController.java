package com.example.serverapp.controller;

// ===== Controller

import com.example.serverapp.common.exception.NotFoundException;
import com.example.serverapp.models.User;
import com.example.serverapp.payload.AuthResult;
import com.example.serverapp.payload.LoginRequest;
import com.example.serverapp.payload.RegisterRequest;
import com.example.serverapp.service.UserService;
import com.example.serverapp.service.dto.RegisterResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpSession;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;
    private final BCryptPasswordEncoder passwordEncoder;

    // ===== Register
    @PostMapping("/register")
    public AuthResult register(@RequestBody RegisterRequest req, HttpSession session) {
        com.example.serverapp.service.dto.RegisterRequest dto = new com.example.serverapp.service.dto.RegisterRequest(
                req.getUserName(), req.getUserEmail(), req.getPassword());
        RegisterResponse saved = userService.register(dto);
        session.setAttribute("USER_ID", saved.getUserId());
        session.setAttribute("USER_EMAIL", saved.getUserEmail());
        session.setAttribute("USER_NAME", saved.getUserName());
        session.setAttribute("USER_ROLE", saved.getUserRole());
        return AuthResult.builder()
                .userId(saved.getUserId())
                .userName(saved.getUserName())
                .userEmail(saved.getUserEmail())
                .userRole(saved.getUserRole())
                .build();
    }

    // ===== Login
    @PostMapping("/login")
    public AuthResult login(@RequestBody LoginRequest req, HttpSession session) {
        User u = userService.findByEmail(req.getUserEmail());
        if (!passwordEncoder.matches(req.getPassword(), u.getUserPassword())) {
            throw new NotFoundException("Invalid email or password");
        }
        session.setAttribute("USER_ID", u.getUserId());
        session.setAttribute("USER_EMAIL", u.getUserEmail());
        session.setAttribute("USER_NAME", u.getUserName());
        session.setAttribute("USER_ROLE", u.getUserRole());
        return AuthResult.builder()
                .userId(u.getUserId())
                .userName(u.getUserName())
                .userEmail(u.getUserEmail())
                .userRole(u.getUserRole())
                .build();
    }

    // ===== Me
    @GetMapping("/me")
    public AuthResult me(HttpSession session) {
        Long id = (Long) session.getAttribute("USER_ID");
        String email = (String) session.getAttribute("USER_EMAIL");
        String name = (String) session.getAttribute("USER_NAME");
        String role = (String) session.getAttribute("USER_ROLE");
        if (id == null)
            throw new NotFoundException("Not logged in");
        return AuthResult.builder()
                .userId(id)
                .userName(name)
                .userEmail(email)
                .userRole(role)
                .build();
    }

    // ===== Logout
    @PostMapping("/logout")
    public void logout(HttpSession session) {
        session.invalidate();
    }
}
