package com.example.serverapp.service.impl;

import com.example.serverapp.common.exception.NotFoundException;
import com.example.serverapp.models.Seats;
import com.example.serverapp.models.Studio;
import com.example.serverapp.repository.SeatsRepository;
import com.example.serverapp.repository.StudioRepository;
import com.example.serverapp.service.StudioService;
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
public class StudioServiceImpl implements StudioService {

    private final StudioRepository studioRepo;
    private final SeatsRepository seatsRepo;

    private StudioDto toDto(Studio s) {
        StudioDto d = new StudioDto();
        d.setStudioId(s.getStudio_id());
        d.setStudioName(s.getStudio_name());
        d.setSeatId(s.getSeats() != null ? s.getSeats().getSeat_id() : null);
        return d;
    }

    @Override
    public List<StudioDto> getAll() {
        return studioRepo.findAll().stream().map(this::toDto).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public Page<StudioDto> list(Pageable pageable) {
        return studioRepo.findAll(pageable).map(this::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public StudioDto get(Long id) {
        Studio s = studioRepo.findById(id).orElseThrow(() -> new NotFoundException("Studio not found"));
        return toDto(s);
    }

    @Override
    public StudioDto create(StudioCreateRequest req) {
        Seats seats = seatsRepo.findById(req.getSeatId())
                .orElseThrow(() -> new NotFoundException("Seat not found"));
        Studio s = Studio.builder()
                .seats(seats)
                .studio_name(req.getStudioName())
                .build();
        return toDto(studioRepo.save(s));
    }

    @Override
    public StudioDto update(Long id, StudioUpdateRequest req) {
        Studio s = studioRepo.findById(id).orElseThrow(() -> new NotFoundException("Studio not found"));
        if (req.getSeatId() != null) {
            Seats seats = seatsRepo.findById(req.getSeatId())
                    .orElseThrow(() -> new NotFoundException("Seat not found"));
            s.setSeats(seats);
        }
        if (req.getStudioName() != null)
            s.setStudio_name(req.getStudioName());
        return toDto(s);
    }

    @Override
    public void delete(Long id) {
        if (!studioRepo.existsById(id))
            throw new NotFoundException("Studio not found");
        studioRepo.deleteById(id);
    }
}
