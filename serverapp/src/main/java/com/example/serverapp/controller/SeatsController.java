package com.example.serverapp.controller;

import com.example.serverapp.service.SeatsService;
import com.example.serverapp.service.dto.*;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/seats")
@RequiredArgsConstructor
public class SeatsController {

    private final SeatsService service;

    @GetMapping("/")
    public List<SeatDto> getAllSeats() {
        return service.getAll();
    }

    @GetMapping
    public Page<SeatDto> list(@RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("seatId").ascending());
        return service.list(pageable);
    }

    @GetMapping("/{id}")
    public SeatDto get(@PathVariable Long id) {
        return service.get(id);
    }

    @PostMapping
    public ResponseEntity<SeatDto> create(@Valid @RequestBody SeatCreateRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(req));
    }

    @PutMapping("/{id}")
    public SeatDto update(@PathVariable Long id, @Valid @RequestBody SeatUpdateRequest req) {
        return service.update(id, req);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
