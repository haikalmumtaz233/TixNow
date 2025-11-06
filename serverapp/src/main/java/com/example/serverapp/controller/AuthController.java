package com.example.serverapp.controller;

import com.example.serverapp.models.User;
import com.example.serverapp.service.UserService;
import com.example.serverapp.payload.AuthResult;
import com.example.serverapp.payload.LoginRequest;
import com.example.serverapp.payload.RegisterRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;

    @GetMapping("/users")
    public List<User> getAllUsers() {
        return userService.getAll();
    }

    @PostMapping("/register")
    public ResponseEntity<AuthResult> register(@Valid @RequestBody RegisterRequest req) {
        User u = userService.register(req.getName(), req.getEmail(), req.getPassword());
        return ResponseEntity.ok(AuthResult.ok(u.getUserEmail(), u.getUserRole())); // ROLE_USER
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResult> login(@Valid @RequestBody LoginRequest req) {
        boolean ok = userService.verifyLogin(req.getEmail(), req.getPassword());
        if (!ok)
            return ResponseEntity.ok(AuthResult.fail("Invalid email or password"));
        var user = userService.findByEmail(req.getEmail());
        return ResponseEntity.ok(AuthResult.ok(user.getUserEmail(), user.getUserRole())); // ROLE_USER / ROLE_ADMIN
    }
}
