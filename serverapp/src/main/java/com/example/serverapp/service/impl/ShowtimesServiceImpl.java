package com.example.serverapp.service.impl;

import com.example.serverapp.common.exception.NotFoundException;
import com.example.serverapp.models.Showtimes;
import com.example.serverapp.repository.ShowtimesRepository;
import com.example.serverapp.service.ShowtimesService;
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
public class ShowtimesServiceImpl implements ShowtimesService {

    private final ShowtimesRepository repo;

    private ShowtimesDto toDto(Showtimes s) {
        ShowtimesDto d = new ShowtimesDto();
        d.setScheduleId(s.getSchedule_id());
        d.setScheduleDate(s.getSchedule_date());
        d.setScheduleTime(s.getSchedule_time());
        d.setPrice(s.getPrice());
        return d;
    }

    @Override
    public List<ShowtimesDto> getAll() {
        return repo.findAll().stream().map(this::toDto).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ShowtimesDto> list(Pageable pageable) {
        return repo.findAll(pageable).map(this::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public ShowtimesDto get(Long id) {
        Showtimes s = repo.findById(id).orElseThrow(() -> new NotFoundException("Showtime not found"));
        return toDto(s);
    }

    @Override
    public ShowtimesDto create(ShowtimesCreateRequest req) {
        Showtimes s = Showtimes.builder()
                .schedule_date(req.getScheduleDate())
                .schedule_time(req.getScheduleTime())
                .price(req.getPrice())
                .build();
        return toDto(repo.save(s));
    }

    @Override
    public ShowtimesDto update(Long id, ShowtimesUpdateRequest req) {
        Showtimes s = repo.findById(id).orElseThrow(() -> new NotFoundException("Showtime not found"));
        if (req.getScheduleDate() != null)
            s.setSchedule_date(req.getScheduleDate());
        if (req.getScheduleTime() != null)
            s.setSchedule_time(req.getScheduleTime());
        if (req.getPrice() != null)
            s.setPrice(req.getPrice());
        return toDto(s);
    }

    @Override
    public void delete(Long id) {
        if (!repo.existsById(id))
            throw new NotFoundException("Showtime not found");
        repo.deleteById(id);
    }
}
