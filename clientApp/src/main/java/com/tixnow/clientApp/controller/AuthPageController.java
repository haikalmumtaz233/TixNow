package com.tixnow.clientApp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AuthPageController {

    @GetMapping("/login")
    public String loginPage() {
        return "views/login";
    }

    @GetMapping("/register")
    public String registerPage() {
        return "views/register";
    }
}
