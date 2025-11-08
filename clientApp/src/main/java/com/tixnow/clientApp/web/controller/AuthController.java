package com.tixnow.clientApp.web.controller;

/* ===== Imports ===== */
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/* ===== Controller ===== */
@Controller
public class AuthController {

    /* ===== Routes ===== */
    @GetMapping("/login")
    public String login() {
        return "views/login";
    }

    @GetMapping("/register")
    public String register() {
        return "views/register";
    }
}
