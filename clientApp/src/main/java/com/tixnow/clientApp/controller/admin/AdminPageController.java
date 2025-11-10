package com.tixnow.clientApp.controller.admin;

import com.tixnow.clientApp.services.MoviesApiService;
import com.tixnow.clientApp.services.ShowtimesApiService;
import com.tixnow.clientApp.services.StudioApiService;
import com.tixnow.clientApp.services.admin.AdminBookingsApiService;
import com.tixnow.clientApp.services.admin.AdminSeatsApiService;
import com.tixnow.clientApp.services.admin.AdminUsersApiService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequiredArgsConstructor
@RequestMapping("/dashboard")
public class AdminPageController {

    private final AdminBookingsApiService bookingsApi;
    private final AdminUsersApiService usersApi;
    private final MoviesApiService moviesApi;
    private final StudioApiService studioApi;
    private final AdminSeatsApiService seatsApi;
    private final ShowtimesApiService showtimesApi;

    @GetMapping({ "", "/" })
    public String index(Model model) {
        model.addAttribute("title", "TixNow — Admin");
        return "index-dashboard";
    }

    @GetMapping("/{section}")
    public String section(@PathVariable String section, Model model) {
        model.addAttribute("title", "TixNow — Admin");
        return "index-dashboard";
    }

    @GetMapping("/{section}/content")
    public String content(@PathVariable String section, Model model) {
        switch (section) {
            case "bookings" -> {
                model.addAttribute("rows", bookingsApi.list());
                return "dashboard/bookings :: content";
            }
            case "users" -> {
                model.addAttribute("rows", usersApi.list());
                return "dashboard/users :: content";
            }
            case "movies" -> {
                model.addAttribute("rows", moviesApi.findAll());
                return "dashboard/movies :: content";
            }
            case "studios" -> {
                model.addAttribute("rows", studioApi.list());
                return "dashboard/studios :: content";
            }
            case "seats" -> {
                model.addAttribute("rows", seatsApi.list());
                return "dashboard/seats :: content";
            }
            case "showtimes" -> {
                model.addAttribute("rows", showtimesApi.listAllFlat());
                return "dashboard/showtimes :: content";
            }
            default -> {
                model.addAttribute("rows", List.of());
                return "dashboard/bookings :: content";
            }
        }
    }
}
