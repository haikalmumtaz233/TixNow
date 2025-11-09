package com.example.serverapp.service.impl;

// ===== Implementation

import com.example.serverapp.common.exception.NotFoundException;
import com.example.serverapp.models.Seats;
import com.example.serverapp.models.Studio;
import com.example.serverapp.repository.SeatsRepository;
import com.example.serverapp.repository.StudioRepository;
import com.example.serverapp.service.StudioService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class StudioServiceImpl implements StudioService {

    private final StudioRepository studioRepository;
    private final SeatsRepository seatsRepository;

    @Override
    @Transactional
    public Studio create(String name) {
        Studio s = new Studio();
        s.setStudio_name(name);
        return studioRepository.save(s);
    }

    @Override
    public List<Studio> findAll() {
        return studioRepository.findAll();
    }

    @Override
    public Studio findById(Long id) {
        return studioRepository.findById(id).orElseThrow(() -> new NotFoundException("Studio not found"));
    }

    @Override
    @Transactional
    public Studio update(Long id, String name) {
        Studio s = findById(id);
        s.setStudio_name(name);
        return studioRepository.save(s);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        Studio s = findById(id);
        studioRepository.delete(s);
    }

    @Override
    @Transactional
    public void seedSeats(Long studioId, int rows, int cols, char startRow) {
        Studio studio = findById(studioId);
        List<Seats> batch = new ArrayList<>();
        for (int r = 0; r < rows; r++) {
            char rowLabel = (char) (startRow + r);
            for (int c = 1; c <= cols; c++) {
                Seats seat = new Seats();
                seat.setStudio(studio);
                seat.setSeat_label(String.valueOf(rowLabel));
                seat.setCol_number(c);
                seat.setIs_disabled(false);
                batch.add(seat);
            }
        }
        seatsRepository.saveAll(batch);
    }
}
