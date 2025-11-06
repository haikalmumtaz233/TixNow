package com.example.serverapp.service.impl;

import com.example.serverapp.common.exception.NotFoundException;
import com.example.serverapp.models.Movie;
import com.example.serverapp.models.Showtimes;
import com.example.serverapp.repository.MovieRepository;
import com.example.serverapp.repository.ShowtimesRepository;
import com.example.serverapp.service.MovieService;
import com.example.serverapp.service.dto.*;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class MovieServiceImpl implements MovieService {

    private final MovieRepository movieRepo;
    private final ShowtimesRepository showRepo;

    private MovieDto toDto(Movie m) {
        MovieDto d = new MovieDto();
        d.setMovieId(m.getMovie_id());
        d.setScheduleId(m.getShowtimes().getSchedule_id());
        d.setMovieName(m.getMovie_name());
        d.setMovieGenre(m.getMovie_genre());
        d.setMovieDuration(m.getMovie_duration());
        d.setMovieDescription(m.getMovie_description());
        d.setMoviePoster(m.getMovie_poster());
        d.setPrice(m.getShowtimes().getPrice());
        d.setScheduleDate(m.getShowtimes().getSchedule_date());
        d.setScheduleTime(m.getShowtimes().getSchedule_time());
        return d;
    }

    @Override
    public List<Movie> getAll() {
        return movieRepo.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Page<MovieDto> list(Pageable pageable, String q) {
        Specification<Movie> spec = (root, cq, cb) -> {
            if (q == null || q.isBlank())
                return cb.conjunction();
            return cb.like(cb.lower(root.get("movie_name")), "%" + q.toLowerCase() + "%");
        };
        return movieRepo.findAll(spec, pageable).map(this::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public MovieDto get(Long id) {
        Movie m = movieRepo.findById(id).orElseThrow(() -> new NotFoundException("Movie not found"));
        return toDto(m);
    }

    @Override
    public MovieDto create(MovieCreateRequest req) {
        Showtimes s = showRepo.findById(req.getScheduleId())
                .orElseThrow(() -> new NotFoundException("Showtime not found"));

        Movie m = Movie.builder()
                .showtimes(s)
                .movie_name(req.getMovieName())
                .movie_genre(req.getMovieGenre())
                .movie_duration(req.getMovieDuration())
                .movie_description(req.getMovieDescription())
                .movie_poster(req.getMoviePoster())
                .build();

        return toDto(movieRepo.save(m));
    }

    @Override
    public MovieDto update(Long id, MovieUpdateRequest req) {
        Movie m = movieRepo.findById(id).orElseThrow(() -> new NotFoundException("Movie not found"));

        if (req.getScheduleId() != null) {
            Showtimes s = showRepo.findById(req.getScheduleId())
                    .orElseThrow(() -> new NotFoundException("Showtime not found"));
            m.setShowtimes(s);
        }
        if (req.getMovieName() != null)
            m.setMovie_name(req.getMovieName());
        if (req.getMovieGenre() != null)
            m.setMovie_genre(req.getMovieGenre());
        if (req.getMovieDuration() != null)
            m.setMovie_duration(req.getMovieDuration());
        if (req.getMovieDescription() != null)
            m.setMovie_description(req.getMovieDescription());
        if (req.getMoviePoster() != null)
            m.setMovie_poster(req.getMoviePoster());

        return toDto(m);
    }

    @Override
    public void delete(Long id) {
        if (!movieRepo.existsById(id))
            throw new NotFoundException("Movie not found");
        movieRepo.deleteById(id);
    }
}
