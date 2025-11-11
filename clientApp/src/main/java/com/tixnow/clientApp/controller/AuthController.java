package com.tixnow.clientApp.controller;

import com.tixnow.clientApp.dto.auth.AuthResult;
import com.tixnow.clientApp.dto.auth.LoginRequest;
import com.tixnow.clientApp.dto.auth.RegisterRequest;
import com.tixnow.clientApp.services.AuthApiService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class AuthController {

    private final AuthApiService authApiService;

    @PostMapping("/login")
    public ResponseEntity<AuthResult> login(@RequestBody LoginRequest req, HttpSession session) {
        AuthResult res = authApiService.login(req, session);
        if (res == null)
            return ResponseEntity.status(401).build();
        return ResponseEntity.ok(res);
    }

    @PostMapping("/register")
    public ResponseEntity<AuthResult> register(@RequestBody RegisterRequest req, HttpSession session) {
        AuthResult res = authApiService.register(req, session);
        return ResponseEntity.ok(res);
    }

    @GetMapping("/me")
    public ResponseEntity<AuthResult> me(HttpSession session) {
        Object cached = session.getAttribute("FE_USER");
        if (cached instanceof AuthResult ar)
            return ResponseEntity.ok(ar);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/logout")
    public ResponseEntity<Void> logout(HttpSession session) {
        authApiService.logout(session);
        return ResponseEntity.ok().build();
    }
}
