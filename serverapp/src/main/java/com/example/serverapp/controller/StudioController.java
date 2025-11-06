package com.example.serverapp.controller;

// import com.example.serverapp.models.Studio;
import com.example.serverapp.service.StudioService;
import com.example.serverapp.service.dto.*;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/studios")
@RequiredArgsConstructor
public class StudioController {

    private final StudioService service;

    @GetMapping("/")
    public List<StudioDto> getAllStudios() {
        return service.getAll();
    }

    @GetMapping
    public Page<StudioDto> list(@RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("studioId").ascending());
        return service.list(pageable);
    }

    @GetMapping("/{id}")
    public StudioDto get(@PathVariable Long id) {
        return service.get(id);
    }

    @PostMapping
    public ResponseEntity<StudioDto> create(@Valid @RequestBody StudioCreateRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(req));
    }

    @PutMapping("/{id}")
    public StudioDto update(@PathVariable Long id, @Valid @RequestBody StudioUpdateRequest req) {
        return service.update(id, req);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
