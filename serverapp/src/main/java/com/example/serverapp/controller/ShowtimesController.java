package com.example.serverapp.controller;

import com.example.serverapp.models.Showtimes;
import com.example.serverapp.service.ShowtimesService;
import com.example.serverapp.service.dto.SeatMapDto;
import com.example.serverapp.service.dto.ShowtimesByDateDto;
import com.example.serverapp.service.dto.ShowtimesCreateRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping
@RequiredArgsConstructor
public class ShowtimesController {

    private final ShowtimesService showtimesService;

    @GetMapping("/api/movies/{movieId}/showtimes")
    public List<ShowtimesByDateDto> byMovieAndDate(
            @PathVariable Long movieId,
            @RequestParam(value = "date", required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return showtimesService.listByMovieAndDate(movieId, date != null ? date : LocalDate.now());
    }

    @GetMapping("/api/showtimes/{scheduleId}/seats")
    public SeatMapDto seatMap(@PathVariable Long scheduleId) {
        return showtimesService.seatMap(scheduleId);
    }

    // ===== NEW: list all showtimes (admin)
    @GetMapping("/admin/showtimes")
    public List<Map<String, Object>> adminListAll() {
        return showtimesService.listAllFlat();
    }

    @PostMapping("/admin/showtimes")
    public Showtimes adminCreate(@RequestBody ShowtimesCreateRequest req) {
        return showtimesService.create(
                req.getMovieId(),
                req.getStudioId(),
                LocalDate.parse(req.getDate()),
                LocalTime.parse(req.getTime()),
                req.getPrice());
    }

    @PostMapping("/admin/showtimes/bulk")
    public List<Showtimes> adminBulkCreate(@RequestBody List<ShowtimesCreateRequest> reqs) {
        return reqs.stream()
                .map(r -> showtimesService.create(
                        r.getMovieId(),
                        r.getStudioId(),
                        LocalDate.parse(r.getDate()),
                        LocalTime.parse(r.getTime()),
                        r.getPrice()))
                .toList();
    }

    @PutMapping("/admin/showtimes/{scheduleId}")
    public Showtimes adminUpdate(@PathVariable Long scheduleId, @RequestBody ShowtimesCreateRequest req) {
        LocalDate date = req.getDate() == null ? null : LocalDate.parse(req.getDate());
        LocalTime time = req.getTime() == null ? null : LocalTime.parse(req.getTime());
        return showtimesService.update(scheduleId, req.getMovieId(), req.getStudioId(), date, time, req.getPrice());
    }

    @DeleteMapping("/admin/showtimes/{scheduleId}")
    public void adminDelete(@PathVariable Long scheduleId) {
        showtimesService.delete(scheduleId);
    }

    @GetMapping("/admin/showtimes/{scheduleId}")
    public Showtimes adminDetail(@PathVariable Long scheduleId) {
        return showtimesService.findById(scheduleId);
    }
}
