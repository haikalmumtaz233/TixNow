package com.example.serverapp.service.impl;

import com.example.serverapp.common.exception.NotFoundException;
import com.example.serverapp.models.Seats;
import com.example.serverapp.repository.SeatsRepository;
import com.example.serverapp.service.SeatsService;
import com.example.serverapp.service.dto.*;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class SeatsServiceImpl implements SeatsService {

    private final SeatsRepository repo;

    private SeatDto toDto(Seats s) {
        SeatDto d = new SeatDto();
        d.setSeatId(s.getSeat_id());
        d.setColNumber(s.getCol_number());
        d.setSeatLabel(s.getSeat_label());
        d.setSeatStatus(s.getSeat_status());
        return d;
    }

    @Override
    public List<SeatDto> getAll() {
        return repo.findAll().stream().map(this::toDto).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public Page<SeatDto> list(Pageable pageable) {
        return repo.findAll(pageable).map(this::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public SeatDto get(Long id) {
        Seats s = repo.findById(id).orElseThrow(() -> new NotFoundException("Seat not found"));
        return toDto(s);
    }

    @Override
    public SeatDto create(SeatCreateRequest req) {
        Seats s = Seats.builder()
                .col_number(req.getColNumber())
                .seat_label(req.getSeatLabel())
                .seat_status(req.getSeatStatus())
                .build();
        return toDto(repo.save(s));
    }

    @Override
    public SeatDto update(Long id, SeatUpdateRequest req) {
        Seats s = repo.findById(id).orElseThrow(() -> new NotFoundException("Seat not found"));
        if (req.getColNumber() != null)
            s.setCol_number(req.getColNumber());
        if (req.getSeatLabel() != null)
            s.setSeat_label(req.getSeatLabel());
        if (req.getSeatStatus() != null)
            s.setSeat_status(req.getSeatStatus());
        return toDto(s);
    }

    @Override
    public void delete(Long id) {
        if (!repo.existsById(id))
            throw new NotFoundException("Seat not found");
        repo.deleteById(id);
    }
}
