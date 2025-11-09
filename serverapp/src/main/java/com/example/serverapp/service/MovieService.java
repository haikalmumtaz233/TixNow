package com.example.serverapp.service;

// ===== Interface

import com.example.serverapp.models.Movie;

import java.util.List;

public interface MovieService {
    Movie create(Movie movie);

    Movie findById(Long id);

    List<Movie> findAll();

    Movie update(Long id, Movie payload);

    void delete(Long id);
}
