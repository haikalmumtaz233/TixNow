package com.example.serverapp.controller;

// ===== Controller

import com.example.serverapp.models.Studio;
import com.example.serverapp.service.StudioService;
import com.example.serverapp.service.dto.StudioCreateRequest;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping
@RequiredArgsConstructor
public class StudioController {

    private final StudioService studioService;

    @PostMapping("/admin/studios")
    public Studio create(@RequestBody StudioCreateRequest req) {
        return studioService.create(req.getStudio_name());
    }

    @GetMapping("/admin/studios")
    public List<Studio> list() {
        return studioService.findAll();
    }

    @GetMapping("/admin/studios/{studioId}")
    public Studio detail(@PathVariable Long studioId) {
        return studioService.findById(studioId);
    }

    @PutMapping("/admin/studios/{studioId}")
    public Studio update(@PathVariable Long studioId, @RequestParam String name) {
        return studioService.update(studioId, name);
    }

    @DeleteMapping("/admin/studios/{studioId}")
    public void delete(@PathVariable Long studioId) {
        studioService.delete(studioId);
    }

    @PostMapping("/admin/studios/{studioId}/seats/seed")
    public void seed(@PathVariable Long studioId, @RequestParam int rows, @RequestParam int cols,
            @RequestParam(defaultValue = "A") String startRow) {
        studioService.seedSeats(studioId, rows, cols, startRow.charAt(0));
    }
}
