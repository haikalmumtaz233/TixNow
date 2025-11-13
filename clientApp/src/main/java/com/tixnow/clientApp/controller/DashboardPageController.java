package com.tixnow.clientApp.controller;

import com.tixnow.clientApp.services.BookingApiService;
import com.tixnow.clientApp.services.MoviesApiService;
import com.tixnow.clientApp.services.ShowtimesApiService;
import com.tixnow.clientApp.services.StudioApiService;
import com.tixnow.clientApp.services.AdminApiService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/dashboard")
@RequiredArgsConstructor
public class DashboardPageController {

    // ===== Services
    private final BookingApiService bookingApiService;
    private final MoviesApiService moviesApiService;
    private final ShowtimesApiService showtimesApiService;
    private final StudioApiService studioApiService;
    private final AdminApiService adminApiService;

    // ===== Pages
    @GetMapping
    public String index(Model model, HttpSession session,
            @RequestHeader(value = "X-Requested-With", required = false) String requestedWith) {
        setSectionModel("bookings", model, session);
        if ("XMLHttpRequest".equals(requestedWith))
            return "dashboard/index :: content";
        return "dashboard/index";
    }

    @GetMapping("/{section}")
    public String section(@PathVariable String section, Model model, HttpSession session,
            @RequestHeader(value = "X-Requested-With", required = false) String requestedWith) {
        setSectionModel(section, model, session);
        if ("XMLHttpRequest".equals(requestedWith))
            return "dashboard/" + section + " :: content";
        return "dashboard/index";
    }

    @GetMapping("/{section}/content")
    public String content(@PathVariable String section, Model model, HttpSession session) {
        setSectionModel(section, model, session);
        return "dashboard/" + section + " :: content";
    }

    // ===== Movies CRUD (proxy)
    @PostMapping("/movies")
    @ResponseBody
    public void createMovie(@RequestBody Map<String, Object> payload, HttpSession session) {
        moviesApiService.adminCreate(payload, session);
    }

    @PutMapping("/movies/{id}")
    @ResponseBody
    public void updateMovie(@PathVariable Long id, @RequestBody Map<String, Object> payload, HttpSession session) {
        moviesApiService.adminUpdate(id, payload, session);
    }

    @DeleteMapping("/movies/{id}")
    @ResponseBody
    public void deleteMovie(@PathVariable Long id, HttpSession session) {
        moviesApiService.adminDelete(id, session);
    }

    // ===== Helper
    private void setSectionModel(String section, Model model, HttpSession session) {
        model.addAttribute("activeSection", section);
        model.addAttribute("loadError", false);
        try {
            switch (section) {
                case "bookings" -> model.addAttribute("rows", bookingApiService.adminList(session));
                case "users" -> model.addAttribute("rows", adminApiService.listUsers(session));
                case "movies" -> model.addAttribute("rows", moviesApiService.findAll());
                case "showtimes" -> model.addAttribute("rows", showtimesApiService.adminListAllFlat());
                case "studios" -> model.addAttribute("rows", studioApiService.list());
                default -> model.addAttribute("rows", List.of());
            }
        } catch (Exception e) {
            model.addAttribute("loadError", true);
            model.addAttribute("rows", List.of());
        }
    }
}
