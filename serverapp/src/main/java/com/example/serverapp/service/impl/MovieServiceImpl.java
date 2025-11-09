package com.example.serverapp.service.impl;

// ===== Implementation

import com.example.serverapp.common.exception.NotFoundException;
import com.example.serverapp.models.Movie;
import com.example.serverapp.repository.MovieRepository;
import com.example.serverapp.service.MovieService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MovieServiceImpl implements MovieService {

    private final MovieRepository movieRepository;

    @Override
    public Movie create(Movie movie) {
        return movieRepository.save(movie);
    }

    @Override
    public Movie findById(Long id) {
        return movieRepository.findById(id).orElseThrow(() -> new NotFoundException("Movie not found"));
    }

    @Override
    public List<Movie> findAll() {
        return movieRepository.findAll();
    }

    @Override
    @Transactional
    public Movie update(Long id, Movie payload) {
        Movie m = findById(id);
        m.setMovie_name(payload.getMovie_name());
        m.setMovie_genre(payload.getMovie_genre());
        m.setMovie_duration(payload.getMovie_duration());
        m.setMovie_description(payload.getMovie_description());
        m.setMovie_poster(payload.getMovie_poster());
        m.setMovie_age_rating(payload.getMovie_age_rating());
        m.setMovie_director(payload.getMovie_director());
        return movieRepository.save(m);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        Movie m = findById(id);
        movieRepository.delete(m);
    }
}
