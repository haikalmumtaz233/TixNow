package com.tixnow.clientApp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MovieController {

    @GetMapping("/detail")
    public String showMovieDetail() {
        return "detail"; // akan mencari templates/detail.html
    }
}
