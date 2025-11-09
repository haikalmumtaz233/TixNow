package com.example.serverapp.service;

// ===== Interface

import com.example.serverapp.models.Seats;

import java.util.List;

public interface SeatsService {
    Seats create(Long studioId, String seatLabel, Integer colNumber);

    Seats findById(Long seatId);

    List<Seats> findByStudio(Long studioId);

    Seats toggleDisabled(Long seatId, boolean disabled);

    Seats updatePosition(Long seatId, String seatLabel, Integer colNumber);

    void delete(Long seatId);
}
