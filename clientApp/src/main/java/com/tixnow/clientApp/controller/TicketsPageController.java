package com.tixnow.clientApp.controller;

import com.tixnow.clientApp.dto.TicketView;
import com.tixnow.clientApp.services.BookingApiService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Controller
public class TicketsPageController {

    private final BookingApiService bookingApiService;

    public TicketsPageController(BookingApiService bookingApiService) {
        this.bookingApiService = bookingApiService;
    }

    @GetMapping("/tickets")
    public String page(Model model, HttpSession session) {
        List<TicketView> all = bookingApiService.listMine(session);
        List<TicketView> upcoming = new ArrayList<>();
        List<TicketView> history = new ArrayList<>();
        ZoneId zone = ZoneId.of("Asia/Jakarta");
        LocalDateTime now = LocalDateTime.now(zone);
        for (TicketView t : all) {
            LocalDate d = parseDate(t.getScheduleDate());
            LocalTime ti = parseTime(t.getScheduleTime());
            LocalDateTime dt = LocalDateTime.of(d, ti);
            if (dt.isAfter(now))
                upcoming.add(t);
            else
                history.add(t);
        }
        model.addAttribute("upcoming", upcoming);
        model.addAttribute("history", history);
        return "views/tickets";
    }

    private LocalDate parseDate(String s) {
        try {
            return LocalDate.parse(s);
        } catch (Exception e) {
            return LocalDate.now();
        }
    }

    private LocalTime parseTime(String s) {
        if (s == null)
            return LocalTime.MIDNIGHT;
        try {
            return LocalTime.parse(s);
        } catch (Exception ignored) {
        }
        try {
            return LocalTime.parse(s, DateTimeFormatter.ofPattern("H:mm"));
        } catch (Exception ignored) {
        }
        try {
            return LocalTime.parse(s, DateTimeFormatter.ofPattern("H:mm:ss"));
        } catch (Exception ignored) {
        }
        try {
            return LocalTime.parse(s.replace('.', ':'), DateTimeFormatter.ofPattern("H:mm"));
        } catch (Exception ignored) {
        }
        return LocalTime.MIDNIGHT;
    }
}
