package com.example.serverapp.controller;

// ===== Controller

import com.example.serverapp.models.Movie;
import com.example.serverapp.service.MovieService;
import com.example.serverapp.service.dto.MovieCreateRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping
@RequiredArgsConstructor
public class MovieController {

    private final MovieService movieService;

    @GetMapping("/api/movies")
    public List<Movie> list() {
        return movieService.findAll();
    }

    @GetMapping("/api/movies/{id}")
    public Movie detail(@PathVariable Long id) {
        return movieService.findById(id);
    }

    @PostMapping("/admin/movies")
    public Movie create(@RequestBody MovieCreateRequest req) {
        Movie m = new Movie();
        m.setMovie_name(req.getMovie_name());
        m.setMovie_genre(req.getMovie_genre());
        m.setMovie_duration(req.getMovie_duration());
        m.setMovie_description(req.getMovie_description());
        m.setMovie_poster(req.getMovie_poster());
        m.setMovie_age_rating(req.getMovie_age_rating());
        m.setMovie_director(req.getMovie_director());
        return movieService.create(m);
    }

    @PutMapping("/admin/movies/{id}")
    public Movie update(@PathVariable Long id, @RequestBody Movie payload) {
        return movieService.update(id, payload);
    }

    @DeleteMapping("/admin/movies/{id}")
    public void delete(@PathVariable Long id) {
        movieService.delete(id);
    }
}
