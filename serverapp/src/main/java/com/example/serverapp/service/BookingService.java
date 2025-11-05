package com.example.serverapp.service;

import com.example.serverapp.service.dto.BookingCreateRequest;
import com.example.serverapp.service.dto.BookingDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface BookingService {
    BookingDto create(BookingCreateRequest req);

    BookingDto get(Long id);

    Page<BookingDto> list(Pageable pageable);
}
