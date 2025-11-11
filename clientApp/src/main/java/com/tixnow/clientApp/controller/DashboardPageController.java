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
        return renderIndex("bookings", model, session);
    }

    @GetMapping("/{section}")
    public String indexSection(@PathVariable String section, Model model, HttpSession session) {
        return renderIndex(section, model, session);
    }

    @GetMapping("/{section}/content")
    public String content(@PathVariable String section, Model model, HttpSession session) {
        boolean loadError = false;
        Object rows = List.of();
        try {
            rows = switch (section) {
                case "bookings" -> bookingApiService.adminList(session);
                case "movies" -> moviesApiService.findAll();
                case "showtimes" -> showtimesApiService.adminListAllFlat();
                case "studios" -> studioApiService.list();
                case "seats", "users", "dashboard" -> List.of();
                default -> List.of();
            };
        } catch (Exception e) {
            loadError = true;
        }
        model.addAttribute("loadError", loadError);
        model.addAttribute("rows", rows);
        return "dashboard/" + section + " :: content";
    }

    private String renderIndex(String section, Model model, HttpSession session) {
        model.addAttribute("title", "TixNow — Admin");
        model.addAttribute("active", section);
        model.addAttribute("content", "dashboard/" + section + " :: content");

        boolean loadError = false;
        Object rows = List.of();
        try {
            rows = switch (section) {
                case "bookings" -> bookingApiService.adminList(session);
                case "movies" -> moviesApiService.findAll();
                case "showtimes" -> showtimesApiService.adminListAllFlat();
                case "studios" -> studioApiService.list();
                case "seats", "users", "dashboard" -> List.of();
                default -> List.of();
            };
        } catch (Exception e) {
            loadError = true;
        }

        model.addAttribute("loadError", loadError);
        model.addAttribute("rows", rows);
        return "index-dashboard";
    }
}
