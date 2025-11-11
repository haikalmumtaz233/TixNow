package com.tixnow.clientApp.controller;

import com.tixnow.clientApp.services.BookingApiService;
import com.tixnow.clientApp.services.MoviesApiService;
import com.tixnow.clientApp.services.ShowtimesApiService;
import com.tixnow.clientApp.services.StudioApiService;
import com.tixnow.clientApp.services.AdminApiService;

import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;

import org.springframework.boot.autoconfigure.security.SecurityProperties.User;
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
    private final AdminApiService adminApiService;

    // ===============================
    // MAIN INDEX (Full Layout)
    // ===============================
    @GetMapping
    public String index(Model model, HttpSession session,
            @RequestHeader(value = "X-Requested-With", required = false) String requestedWith) {
        setSectionModel("bookings", model, session); // default tampil bookings

        // Jika request dari AJAX (fetch), kirim fragment saja
        if ("XMLHttpRequest".equals(requestedWith)) {
            return "dashboard/index :: content";
        }

        // Jika normal (full page)
        return "dashboard/index";
    }

    // ===============================
    // LOAD FRAGMENT SAJA
    // ===============================
    @GetMapping("/{section}")
    public String section(@PathVariable String section, Model model, HttpSession session,
            @RequestHeader(value = "X-Requested-With", required = false) String requestedWith) {

        setSectionModel(section, model, session);

        // jika request dari fetch(), return fragment
        if ("XMLHttpRequest".equals(requestedWith)) {
            return "dashboard/" + section + " :: content";
        }

        // kalau user akses langsung, tetap render index layout
        return "dashboard/index";
    }

    // Endpoint lama (masih bisa dipakai oleh sidebar script lama)
    @GetMapping("/{section}/content")
    public String content(@PathVariable String section, Model model, HttpSession session) {
        setSectionModel(section, model, session);
        return "dashboard/" + section + " :: content";
    }

    // ===============================
    // Helper Function
    // ===============================
    private void setSectionModel(String section, Model model, HttpSession session) {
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