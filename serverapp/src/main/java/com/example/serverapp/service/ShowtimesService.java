package com.example.serverapp.service;

import com.example.serverapp.models.Showtimes;
import com.example.serverapp.service.dto.SeatMapDto;
import com.example.serverapp.service.dto.ShowtimesByDateDto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Map;

public interface ShowtimesService {
    List<ShowtimesByDateDto> listByMovieAndDate(Long movieId, LocalDate date);

    List<Map<String, Object>> listAllFlat();

    SeatMapDto seatMap(Long scheduleId);

    Showtimes create(Long movieId, Long studioId, LocalDate date, LocalTime time, BigDecimal price);

    Showtimes update(Long scheduleId, Long movieId, Long studioId, LocalDate date, LocalTime time, BigDecimal price);

    void delete(Long scheduleId);

    Showtimes findById(Long scheduleId);
}
