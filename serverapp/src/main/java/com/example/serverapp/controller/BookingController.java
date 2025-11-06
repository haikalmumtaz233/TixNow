package com.example.serverapp.controller;

// import com.example.serverapp.models.Booking;
import com.example.serverapp.service.BookingService;
import com.example.serverapp.service.dto.*;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bookings")
@RequiredArgsConstructor
public class BookingController {

    private final BookingService service;

    @GetMapping("/")
    public List<BookingDto> getAllBookings() {
        return service.getAll();
    }

    @GetMapping
    public Page<BookingDto> list(@RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("booking_id").descending());
        return service.list(pageable);
    }

    @GetMapping("/{id}")
    public BookingDto get(@PathVariable Long id) {
        return service.get(id);
    }

    @PostMapping
    public ResponseEntity<BookingDto> create(@Valid @RequestBody BookingCreateRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(req));
    }
}
