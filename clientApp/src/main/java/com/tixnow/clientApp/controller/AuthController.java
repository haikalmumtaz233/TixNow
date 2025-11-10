package com.tixnow.clientApp.controller;

import com.tixnow.clientApp.dto.auth.AuthResult;
import com.tixnow.clientApp.dto.auth.LoginRequest;
import com.tixnow.clientApp.dto.auth.RegisterRequest;
import com.tixnow.clientApp.services.AuthApiService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class AuthController {

    private final AuthApiService authApiService;

    @PostMapping("/login")
    public ResponseEntity<AuthResult> login(@RequestBody Map<String, String> body, HttpSession session) {
        LoginRequest req = new LoginRequest();
        req.setEmail(body.get("email"));
        req.setUserEmail(body.getOrDefault("userEmail", req.getEmail()));
        req.setPassword(body.get("password"));
        AuthResult result = authApiService.login(req, session);
        session.setAttribute("FE_USER", result);
        return ResponseEntity.ok(result);
    }

    @PostMapping("/register")
    public ResponseEntity<AuthResult> register(@RequestBody RegisterRequest req, HttpSession session) {
        AuthResult result = authApiService.register(req, session);
        session.setAttribute("FE_USER", result);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/me")
    public ResponseEntity<AuthResult> me(HttpSession session) {
        Object u = session.getAttribute("FE_USER");
        if (u instanceof AuthResult r)
            return ResponseEntity.ok(r);
        AuthResult r = authApiService.me(session);
        session.setAttribute("FE_USER", r);
        return ResponseEntity.ok(r);
    }

    @PostMapping("/logout")
    public ResponseEntity<Void> logout(HttpSession session) {
        authApiService.logout(session);
        return ResponseEntity.noContent().build();
    }
}
