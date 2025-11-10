package com.tixnow.clientApp.controller.admin;

import com.tixnow.clientApp.dto.auth.AuthResult;
import com.tixnow.clientApp.dto.auth.LoginRequest;
import com.tixnow.clientApp.services.AuthApiService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/admin/auth")
public class AdminAuthController {

    private final AuthApiService authApiService;

    @PostMapping("/login")
    public ResponseEntity<AuthResult> login(@RequestBody LoginRequest req, HttpSession session) {
        AuthResult res = authApiService.login(req, session);
        if (res == null)
            return ResponseEntity.status(401).build();
        if (res.getUserRole() == null || !"ADMIN".equalsIgnoreCase(res.getUserRole()))
            return ResponseEntity.status(403).build();
        session.setAttribute("FE_USER", res);
        return ResponseEntity.ok(res);
    }

    @PostMapping("/logout")
    public ResponseEntity<Void> logout(HttpSession session) {
        authApiService.logout(session);
        session.removeAttribute("FE_USER");
        return ResponseEntity.noContent().build();
    }
}
