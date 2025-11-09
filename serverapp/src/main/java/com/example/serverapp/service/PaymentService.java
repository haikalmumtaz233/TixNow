package com.example.serverapp.service;

// ===== Interface

import com.example.serverapp.service.dto.BookingConfirmedDto;
import com.example.serverapp.service.dto.ConfirmPaymentRequest;
import com.example.serverapp.service.dto.TicketVerifyDto;

public interface PaymentService {
    BookingConfirmedDto confirm(Long bookingId, ConfirmPaymentRequest req, String username);

    TicketVerifyDto verify(String ticketCode);
}
