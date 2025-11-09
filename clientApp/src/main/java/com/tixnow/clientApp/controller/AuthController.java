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
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthApiService authApi;

    // ===== Login =====
    @PostMapping("/login")
    public ResponseEntity<AuthResult> doLogin(@RequestBody LoginRequest req, HttpSession session) {
        AuthResult ar = authApi.login(req, session);
        session.setAttribute("FE_USER", ar);
        return ResponseEntity.ok(ar);
    }

    // ===== Register =====
    @PostMapping("/register")
    public ResponseEntity<AuthResult> doRegister(@RequestBody RegisterRequest req, HttpSession session) {
        AuthResult ar = authApi.register(req, session);
        session.setAttribute("FE_USER", ar);
        return ResponseEntity.ok(ar);
    }

    // ===== Me (cek login state untuk navbar) =====
    @GetMapping("/me")
    public ResponseEntity<AuthResult> me(HttpSession session) {
        AuthResult ar = (AuthResult) session.getAttribute("FE_USER");
        if (ar == null)
            return ResponseEntity.status(401).build();
        return ResponseEntity.ok(ar);
    }

    // ===== Logout =====
    @PostMapping("/logout")
    public ResponseEntity<Void> logout(HttpSession session) {
        try {
            authApi.logout(session);
        } catch (Exception ignored) {
        }
        session.removeAttribute("FE_USER");
        return ResponseEntity.noContent().build();
    }
}
