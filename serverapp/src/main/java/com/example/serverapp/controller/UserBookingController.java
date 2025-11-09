package com.example.serverapp.controller;

import com.example.serverapp.repository.UserBookingQueryRepository;
import com.example.serverapp.repository.projection.UserBookingRow;
import jakarta.servlet.http.HttpSession;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/bookings")
public class UserBookingController {

    private final UserBookingQueryRepository repo;

    public UserBookingController(UserBookingQueryRepository repo) {
        this.repo = repo;
    }

    @GetMapping("/me")
    public List<UserBookingRow> mine(HttpSession session) {
        Object userId = session.getAttribute("USER_ID");
        Object email = session.getAttribute("username");
        if (email == null)
            email = session.getAttribute("userEmail");
        if (email != null)
            return repo.findAllByUserEmail(String.valueOf(email));
        if (userId != null)
            return repo.findAllByUserId(Long.valueOf(String.valueOf(userId)));
        throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Not logged in");
    }
}
