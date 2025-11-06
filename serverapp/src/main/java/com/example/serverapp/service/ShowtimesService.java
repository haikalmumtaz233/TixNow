package com.example.serverapp.service;

import com.example.serverapp.service.dto.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface ShowtimesService {

    List<ShowtimesDto> getAll();

    Page<ShowtimesDto> list(Pageable pageable);

    ShowtimesDto get(Long id);

    ShowtimesDto create(ShowtimesCreateRequest req);

    ShowtimesDto update(Long id, ShowtimesUpdateRequest req);

    void delete(Long id);
}
