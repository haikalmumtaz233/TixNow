package com.example.serverapp.service.impl;

// ===== Implementation

import com.example.serverapp.common.exception.NotFoundException;
import com.example.serverapp.models.*;
import com.example.serverapp.repository.*;
import com.example.serverapp.service.PaymentService;
import com.example.serverapp.service.dto.BookingConfirmedDto;
import com.example.serverapp.service.dto.ConfirmPaymentRequest;
import com.example.serverapp.service.dto.TicketDto;
import com.example.serverapp.service.dto.TicketVerifyDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {

    private final PaymentsRepository paymentsRepository;
    private final BookingRepository bookingRepository;
    private final BookingSeatRepository bookingSeatRepository;
    private final ShowtimeSeatRepository showtimeSeatRepository;

    @Override
    @Transactional
    public BookingConfirmedDto confirm(Long bookingId, ConfirmPaymentRequest req, String username) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new NotFoundException("Booking not found"));
        List<BookingSeat> details = bookingSeatRepository.findByBooking_Booking_id(bookingId);
        BigDecimal total = details.stream().map(BookingSeat::getPrice_paid).reduce(BigDecimal.ZERO, BigDecimal::add);
        Payments p = new Payments();
        p.setBooking(booking);
        p.setPayment_method(req.getPaymentMethod());
        p.setPayment_amount(total);
        p.setPayment_status("PAID");
        p.setPaid_at(LocalDateTime.now());
        paymentsRepository.save(p);
        for (BookingSeat bs : details) {
            ShowtimeSeat ss = showtimeSeatRepository.findByShowtime_Schedule_idAndSeat_Seat_id(
                    booking.getShowtime().getSchedule_id(), bs.getSeat().getSeat_id()).orElse(null);
            if (ss != null) {
                ss.setStatus("PAID");
                ss.setHold_until(null);
                showtimeSeatRepository.save(ss);
            }
        }
        List<TicketDto> tickets = new ArrayList<>();
        for (BookingSeat bs : details) {
            String qr = "TIXNOW|" + bs.getTicket_code() + "|" + booking.getShowtime().getSchedule_id() + "|"
                    + bs.getSeat().getSeat_label() + bs.getSeat().getCol_number();
            tickets.add(new TicketDto(bs.getTicket_code(), qr));
        }
        return new BookingConfirmedDto(booking.getTicket_code(), booking.getShowtime().getSchedule_id(), tickets,
                total);
    }

    @Override
    public TicketVerifyDto verify(String ticketCode) {
        BookingSeat bs = bookingSeatRepository.findByTicket_code(ticketCode).orElse(null);
        if (bs == null) {
            return new TicketVerifyDto(false, "Ticket not found");
        }
        Payments pay = paymentsRepository.findByBooking_Booking_id(bs.getBooking().getBooking_id()).orElse(null);
        if (pay == null || !"PAID".equalsIgnoreCase(pay.getPayment_status())) {
            return new TicketVerifyDto(false, "Ticket not paid");
        }
        return new TicketVerifyDto(true, "OK");
    }
}
