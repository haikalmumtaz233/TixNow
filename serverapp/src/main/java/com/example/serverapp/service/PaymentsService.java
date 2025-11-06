package com.example.serverapp.service;

import com.example.serverapp.service.dto.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface PaymentsService {
    List<PaymentsDto> getAll();

    Page<PaymentsDto> list(Pageable pageable, Long bookingId);

    PaymentsDto get(Long id);

    PaymentsDto create(PaymentsCreateRequest req);

    PaymentsDto update(Long id, PaymentsUpdateRequest req);

    void delete(Long id);
}
