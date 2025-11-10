package com.example.serverapp.controller;

import com.example.serverapp.repository.UserBookingQueryRepository;
import com.example.serverapp.repository.projection.TicketProjection;
import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@RestController
public class UserBookingController {

    private final UserBookingQueryRepository queryRepository;

    public UserBookingController(UserBookingQueryRepository queryRepository) {
        this.queryRepository = queryRepository;
    }

    @GetMapping("/api/bookings/me")
    public List<Map<String, Object>> myBookings(HttpSession session) {
        String email = (String) session.getAttribute("USER_EMAIL");
        if (email == null)
            email = (String) session.getAttribute("email");
        if (email == null)
            email = (String) session.getAttribute("username");
        if (email == null || email.isBlank())
            return List.of();

        List<TicketProjection> rows = queryRepository.findAllForEmail(email);
        List<Map<String, Object>> out = new ArrayList<>();
        for (TicketProjection r : rows) {
            Map<String, Object> m = new LinkedHashMap<>();
            m.put("bookingId", r.getBookingId());
            m.put("code", r.getCode());
            m.put("movieId", r.getMovieId());
            m.put("title", r.getTitle());
            m.put("poster", r.getPoster());
            m.put("scheduleDate", r.getScheduleDate());
            m.put("scheduleTime", r.getScheduleTime());
            m.put("studioName", r.getStudioName());
            m.put("total", r.getTotal());
            m.put("seatCodes", r.getSeatCodes());
            out.add(m);
        }
        return out;
    }
}
