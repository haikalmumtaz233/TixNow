package com.example.serverapp.service.impl;

// ===== Implementation

import com.example.serverapp.common.exception.NotFoundException;
import com.example.serverapp.models.*;
import com.example.serverapp.repository.*;
import com.example.serverapp.service.BookingService;
import com.example.serverapp.service.dto.BookingPendingDto;
import com.example.serverapp.service.dto.CreateBookingRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;

@Service
@RequiredArgsConstructor
public class BookingServiceImpl implements BookingService {

    private final ShowtimesRepository showtimesRepository;
    private final SeatsRepository seatsRepository;
    private final ShowtimeSeatRepository showtimeSeatRepository;
    private final BookingRepository bookingRepository;
    private final BookingSeatRepository bookingSeatRepository;
    private final UserRepository userRepository;

    @Override
    @Transactional
    public BookingPendingDto createPending(CreateBookingRequest req, String username) {
        Showtimes showtime = showtimesRepository.findById(req.getScheduleId())
                .orElseThrow(() -> new NotFoundException("Showtime not found"));
        List<Seats> seats = seatsRepository.findAllById(req.getSeatIds());
        if (seats.size() != req.getSeatIds().size()) {
            throw new NotFoundException("Some seats not found");
        }
        for (Seats seat : seats) {
            ShowtimeSeat ss = showtimeSeatRepository
                    .findByShowtime_Schedule_idAndSeat_Seat_id(req.getScheduleId(), seat.getSeat_id()).orElse(null);
            if (ss == null) {
                ss = new ShowtimeSeat();
                ss.setShowtime(showtime);
                ss.setSeat(seat);
            }
            if ("BOOKED".equalsIgnoreCase(ss.getStatus()) || "PAID".equalsIgnoreCase(ss.getStatus())) {
                throw new NotFoundException("Seat already taken");
            }
            ss.setStatus("HOLD");
            ss.setHold_until(LocalDateTime.now().plusMinutes(5));
            showtimeSeatRepository.save(ss);
        }
        Booking booking = new Booking();
        booking.setShowtime(showtime);
        booking.setTicket_code(makeCode());
        booking.setBook_count(seats.size());
        if (username != null) {
            userRepository.findByUserEmail(username).ifPresent(booking::setUser);
        }
        booking = bookingRepository.save(booking);
        BigDecimal total = BigDecimal.ZERO;
        List<String> seatCodes = new ArrayList<>();
        for (Seats s : seats) {
            BookingSeat bs = new BookingSeat();
            bs.setBooking(booking);
            bs.setSeat(s);
            bs.setTicket_code(makeTicket());
            bs.setPrice_paid(showtime.getPrice());
            bookingSeatRepository.save(bs);
            total = total.add(showtime.getPrice());
            seatCodes.add(s.getSeat_label() + s.getCol_number());
        }
        return new BookingPendingDto(booking.getBooking_id(), booking.getTicket_code(), showtime.getSchedule_id(),
                seatCodes, total);
    }

    @Override
    public Booking findById(Long bookingId) {
        return bookingRepository.findById(bookingId).orElseThrow(() -> new NotFoundException("Booking not found"));
    }

    @Override
    public List<Booking> listMine(Long userId) {
        return bookingRepository.findByUserId(userId);
    }

    @Override
    public List<Booking> listAll() {
        return bookingRepository.findAll();
    }

    private String makeCode() {
        return "TIX-" + UUID.randomUUID().toString().replace("-", "").substring(0, 8).toUpperCase();
    }

    private String makeTicket() {
        return UUID.randomUUID().toString().replace("-", "").substring(0, 12).toUpperCase();
    }
}
