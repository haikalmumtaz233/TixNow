package com.example.serverapp.controller;

// ===== Controller

import com.example.serverapp.service.PaymentService;
import com.example.serverapp.service.dto.BookingConfirmedDto;
import com.example.serverapp.service.dto.ConfirmPaymentRequest;
import com.example.serverapp.service.dto.TicketVerifyDto;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpSession;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class PaymentsController {

    private final PaymentService paymentService;

    // ===== Confirm mock payment
    @PostMapping("/bookings/{bookingId}/confirm")
    public BookingConfirmedDto confirm(@PathVariable Long bookingId,
            @RequestBody ConfirmPaymentRequest req,
            HttpSession session) {
        String username = (String) session.getAttribute("USER_EMAIL");
        if (username == null)
            username = "guest";
        return paymentService.confirm(bookingId, req, username);
    }

    // ===== Verify ticket QR
    @GetMapping("/tickets/verify")
    public TicketVerifyDto verify(@RequestParam String ticketCode) {
        return paymentService.verify(ticketCode);
    }
}
