package com.example.serverapp.service;

import com.example.serverapp.service.dto.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ShowtimesService {
    Page<ShowtimesDto> list(Pageable pageable);

    ShowtimesDto get(Long id);

    ShowtimesDto create(ShowtimesCreateRequest req);

    ShowtimesDto update(Long id, ShowtimesUpdateRequest req);

    void delete(Long id);
}
