// ===== BookingController.java
package com.example.serverapp.controller;

import com.example.serverapp.models.Booking;
import com.example.serverapp.service.BookingService;
import com.example.serverapp.service.dto.BookingPendingDto;
import com.example.serverapp.service.dto.CreateBookingRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpSession;
import java.util.List;

@RestController
@RequestMapping
@RequiredArgsConstructor
public class BookingController {

    private final BookingService bookingService;

    @PostMapping("/api/bookings")
    public BookingPendingDto create(@RequestBody CreateBookingRequest req, HttpSession session) {
        String username = (String) session.getAttribute("USER_EMAIL");
        if (username == null)
            username = "guest";
        return bookingService.createPending(req, username);
    }

    @GetMapping("/api/bookings/{id}")
    public Booking detail(@PathVariable Long id) {
        return bookingService.findById(id);
    }

    @GetMapping("/api/bookings")
    public List<Booking> myBookings(HttpSession session) {
        Long userId = (Long) session.getAttribute("USER_ID");
        return bookingService.listMine(userId);
    }

    @GetMapping("/admin/bookings")
    public List<Booking> allBookings() {
        return bookingService.listAll();
    }

    @GetMapping("/admin/bookings/{id}")
    public Booking adminDetail(@PathVariable Long id) {
        return bookingService.findById(id);
    }
}
