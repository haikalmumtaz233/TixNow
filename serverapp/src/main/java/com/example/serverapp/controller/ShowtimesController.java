package com.example.serverapp.controller;

import com.example.serverapp.service.ShowtimesService;
import com.example.serverapp.service.dto.*;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/showtimes")
@RequiredArgsConstructor
public class ShowtimesController {

    private final ShowtimesService service;

    @GetMapping("/")
    public List<ShowtimesDto> getAllShowtimes() {
        return service.getAll();
    }

    @GetMapping
    public Page<ShowtimesDto> list(@RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size,
                Sort.by("schedule_date").ascending().and(Sort.by("schedule_time")));
        return service.list(pageable);
    }

    @GetMapping("/{id}")
    public ShowtimesDto get(@PathVariable Long id) {
        return service.get(id);
    }

    @PostMapping
    public ResponseEntity<ShowtimesDto> create(@Valid @RequestBody ShowtimesCreateRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(req));
    }

    @PutMapping("/{id}")
    public ShowtimesDto update(@PathVariable Long id, @Valid @RequestBody ShowtimesUpdateRequest req) {
        return service.update(id, req);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
