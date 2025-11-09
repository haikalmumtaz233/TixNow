// ===== Implementation
package com.example.serverapp.service.impl;

import com.example.serverapp.common.exception.NotFoundException;
import com.example.serverapp.models.Seats;
import com.example.serverapp.models.Studio;
import com.example.serverapp.repository.SeatsRepository;
import com.example.serverapp.repository.StudioRepository;
import com.example.serverapp.service.SeatsService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SeatsServiceImpl implements SeatsService {

    private final SeatsRepository seatsRepository;
    private final StudioRepository studioRepository;

    @Override
    @Transactional
    public Seats create(Long studioId, String seatLabel, Integer colNumber) {
        Studio studio = studioRepository.findById(studioId)
                .orElseThrow(() -> new NotFoundException("Studio not found"));
        Seats s = new Seats();
        s.setStudio(studio);
        s.setSeat_label(seatLabel);
        s.setCol_number(colNumber);
        s.setIs_disabled(false);
        return seatsRepository.save(s);
    }

    // ===== Read
    @Override
    @Transactional(readOnly = true)
    public Seats findById(Long seatId) {
        return seatsRepository.findById(seatId).orElseThrow(() -> new NotFoundException("Seat not found"));
    }

    @Override
    @Transactional(readOnly = true)
    public List<Seats> findByStudio(Long studioId) {
        return seatsRepository.findByStudio_Studio_idOrderBySeat_labelAscCol_numberAsc(studioId);
    }

    // ===== Update
    @Override
    @Transactional
    public Seats toggleDisabled(Long seatId, boolean disabled) {
        Seats s = findById(seatId);
        s.setIs_disabled(disabled);
        return seatsRepository.save(s);
    }

    @Override
    @Transactional
    public Seats updatePosition(Long seatId, String seatLabel, Integer colNumber) {
        Seats s = findById(seatId);
        s.setSeat_label(seatLabel);
        s.setCol_number(colNumber);
        return seatsRepository.save(s);
    }

    // ===== Delete
    @Override
    @Transactional
    public void delete(Long seatId) {
        Seats s = findById(seatId);
        seatsRepository.delete(s);
    }
}
