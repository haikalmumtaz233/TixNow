package com.example.serverapp.service;

import com.example.serverapp.service.dto.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface PaymentsService {
    Page<PaymentsDto> list(Pageable pageable, Long bookingId);

    PaymentsDto get(Long id);

    PaymentsDto create(PaymentsCreateRequest req);

    PaymentsDto update(Long id, PaymentsUpdateRequest req);

    void delete(Long id);
}
