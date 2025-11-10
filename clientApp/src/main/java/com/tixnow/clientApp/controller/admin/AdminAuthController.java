package com.tixnow.clientApp.controller.admin;

import com.tixnow.clientApp.dto.auth.AuthResult;
import com.tixnow.clientApp.dto.auth.LoginRequest;
import com.tixnow.clientApp.services.AuthApiService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
public class AdminAuthController {

    private final AuthApiService authApiService;

    @GetMapping("/admin/login")
    public String page(Model model) {
        return "dashboard/login";
    }

    @PostMapping("/admin/login")
    @ResponseBody
    public ResponseEntity<AuthResult> adminLogin(@RequestBody LoginRequest req, HttpSession session) {
        if (req == null || req.getEmail() == null || req.getEmail().isBlank() || req.getPassword() == null
                || req.getPassword().isBlank()) {
            return ResponseEntity.badRequest().build();
        }
        AuthResult res = authApiService.login(new LoginRequest(req.getEmail(), req.getPassword()), session);
        if (res == null || res.getUserRole() == null || !"ADMIN".equalsIgnoreCase(res.getUserRole())) {
            return ResponseEntity.status(403).build();
        }
        return ResponseEntity.ok(res);
    }

    @PostMapping("/admin/auth/logout")
    public ResponseEntity<Void> logout(HttpSession session) {
        authApiService.logout(session);
        return ResponseEntity.ok().build();
    }
}
