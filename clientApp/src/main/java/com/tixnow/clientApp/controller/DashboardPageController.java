package com.tixnow.clientApp.controller;

import com.tixnow.clientApp.services.BookingApiService;
import com.tixnow.clientApp.services.MoviesApiService;
import com.tixnow.clientApp.services.ShowtimesApiService;
import com.tixnow.clientApp.services.StudioApiService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/dashboard")
@RequiredArgsConstructor
public class DashboardPageController {

    private final BookingApiService bookingApiService;
    private final MoviesApiService moviesApiService;
    private final ShowtimesApiService showtimesApiService;
    private final StudioApiService studioApiService;

    @GetMapping
    public String index(Model model, HttpSession session) {
        model.addAttribute("title", "TixNow — Admin");
        model.addAttribute("active", "bookings");
        model.addAttribute("content", "dashboard/bookings :: content");
        boolean loadError = false;
        Object rows;
        try {
            rows = bookingApiService.adminList(session);
        } catch (Exception e) {
            loadError = true;
            rows = List.of();
        }
        model.addAttribute("loadError", loadError);
        model.addAttribute("rows", rows);
        return "index-dashboard";
    }

    @GetMapping("/{section}/content")
    public String content(@PathVariable String section, Model model, HttpSession session) {
        switch (section) {
            case "bookings" -> {
                boolean loadError = false;
                Object rows;
                try {
                    rows = bookingApiService.adminList(session);
                } catch (Exception e) {
                    loadError = true;
                    rows = List.of();
                }
                model.addAttribute("loadError", loadError);
                model.addAttribute("rows", rows);
            }
            case "movies" -> model.addAttribute("rows", moviesApiService.findAll());
            case "showtimes" -> model.addAttribute("rows", showtimesApiService.adminListAllFlat());
            case "studios" -> model.addAttribute("rows", studioApiService.list());
            case "seats" -> model.addAttribute("rows", List.of());
            case "users" -> model.addAttribute("rows", List.of());
            default -> model.addAttribute("rows", List.of());
        }
        return "dashboard/" + section + " :: content";
    }
}
