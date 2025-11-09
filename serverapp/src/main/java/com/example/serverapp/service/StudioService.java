package com.example.serverapp.service;

// ===== Interface

import com.example.serverapp.models.Studio;

import java.util.List;

public interface StudioService {
    Studio create(String name);

    List<Studio> findAll();

    Studio findById(Long id);

    Studio update(Long id, String name);

    void delete(Long id);

    void seedSeats(Long studioId, int rows, int cols, char startRow);
}
