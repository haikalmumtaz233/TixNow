package com.example.serverapp.service;

import com.example.serverapp.service.dto.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface SeatsService {
    Page<SeatDto> list(Pageable pageable);

    SeatDto get(Long id);

    SeatDto create(SeatCreateRequest req);

    SeatDto update(Long id, SeatUpdateRequest req);

    void delete(Long id);
}
