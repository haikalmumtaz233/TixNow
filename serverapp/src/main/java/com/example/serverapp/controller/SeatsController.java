package com.example.serverapp.controller;

// ===== Controller

import com.example.serverapp.models.Seats;
import com.example.serverapp.service.SeatsService;
import com.example.serverapp.service.dto.SeatCreateRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping
@RequiredArgsConstructor
public class SeatsController {

    private final SeatsService seatsService;

    @GetMapping("/admin/studios/{studioId}/seats")
    public List<Seats> byStudio(@PathVariable Long studioId) {
        return seatsService.findByStudio(studioId);
    }

    @GetMapping("/admin/seats/{seatId}")
    public Seats detail(@PathVariable Long seatId) {
        return seatsService.findById(seatId);
    }

    @PostMapping("/admin/seats")
    public Seats create(@RequestBody SeatCreateRequest req) {
        return seatsService.create(req.getStudioId(), req.getSeatLabel(), req.getColNumber());
    }

    @PostMapping("/admin/seats/bulk")
    public List<Seats> bulk(@RequestBody List<SeatCreateRequest> reqs) {
        return reqs.stream()
                .map(r -> seatsService.create(r.getStudioId(), r.getSeatLabel(), r.getColNumber()))
                .toList();
    }

    @PutMapping("/admin/seats/{seatId}")
    public Seats update(@PathVariable Long seatId, @RequestBody SeatCreateRequest req) {
        return seatsService.updatePosition(seatId, req.getSeatLabel(), req.getColNumber());
    }

    @PatchMapping("/admin/seats/{seatId}/disabled")
    public Seats toggle(@PathVariable Long seatId, @RequestParam boolean value) {
        return seatsService.toggleDisabled(seatId, value);
    }

    @DeleteMapping("/admin/seats/{seatId}")
    public void delete(@PathVariable Long seatId) {
        seatsService.delete(seatId);
    }
}
