package com.example.serverapp.service;

import com.example.serverapp.models.Booking;
import com.example.serverapp.repository.projection.AdminBookingRow;
import com.example.serverapp.service.dto.BookingPendingDto;
import com.example.serverapp.service.dto.CreateBookingRequest;

import java.util.List;

public interface BookingService {
    BookingPendingDto createPending(CreateBookingRequest req, String username);

    Booking findById(Long bookingId);

    List<Booking> listMine(Long userId);

    List<Booking> listAll();

    List<AdminBookingRow> listAllAdminFlat();
}
