package com.example.serverapp.service.impl;

import com.example.serverapp.common.exception.NotFoundException;
import com.example.serverapp.models.Booking;
import com.example.serverapp.models.BookingSeat;
import com.example.serverapp.models.Seats;
import com.example.serverapp.models.Showtimes;
import com.example.serverapp.models.User;
import com.example.serverapp.repository.BookingRepository;
import com.example.serverapp.repository.BookingSeatRepository;
import com.example.serverapp.repository.SeatsRepository;
import com.example.serverapp.repository.ShowtimesRepository;
import com.example.serverapp.repository.UserRepository;
import com.example.serverapp.repository.projection.AdminBookingRow;
import com.example.serverapp.service.BookingService;
import com.example.serverapp.service.dto.BookingPendingDto;
import com.example.serverapp.service.dto.CreateBookingRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.*;

@Service
@RequiredArgsConstructor
public class BookingServiceImpl implements BookingService {

    private final ShowtimesRepository showtimesRepository;
    private final SeatsRepository seatsRepository;
    private final BookingRepository bookingRepository;
    private final BookingSeatRepository bookingSeatRepository;
    private final UserRepository userRepository;

    @Override
    @Transactional
    public BookingPendingDto createPending(CreateBookingRequest req, String username) {
        Showtimes showtime = showtimesRepository.findById(req.getScheduleId())
                .orElseThrow(() -> new NotFoundException("Showtime not found"));

        if (req.getSeatIds() == null || req.getSeatIds().isEmpty()) {
            throw new NotFoundException("No seats selected");
        }

        List<Seats> seats = seatsRepository.findAllById(req.getSeatIds());
        if (seats.size() != req.getSeatIds().size()) {
            throw new NotFoundException("Some seats not found");
        }

        Long studioId = showtime.getStudio().getStudio_id();
        boolean sameStudio = seats.stream()
                .allMatch(s -> Objects.equals(s.getStudio().getStudio_id(), studioId));
        if (!sameStudio) {
            throw new NotFoundException("Seats do not belong to the showtime studio");
        }

        long taken = bookingSeatRepository.countTakenSeats(showtime.getSchedule_id(), req.getSeatIds());
        if (taken > 0) {
            throw new NotFoundException("One or more seats already booked");
        }

        Booking booking = new Booking();
        booking.setSchedule(showtime);
        booking.setCode(makeCode());
        booking.setTotalAmount(BigDecimal.ZERO);

        if (username != null) {
            Object found = userRepository.findByUserEmail(username);
            if (found instanceof Optional<?> opt) {
                opt.ifPresent(o -> booking.setIdUser(((User) o).getUserId()));
            } else if (found instanceof User u) {
                booking.setIdUser(u.getUserId());
            }
        }

        bookingRepository.save(booking);

        BigDecimal total = BigDecimal.ZERO;
        List<String> seatCodes = new ArrayList<>();
        for (Seats s : seats) {
            BookingSeat bs = new BookingSeat();
            bs.setBooking(booking);
            bs.setSeat(s);
            bs.setPricePaid(showtime.getPrice());
            bookingSeatRepository.save(bs);
            total = total.add(showtime.getPrice());
            seatCodes.add(s.getSeat_label() + s.getCol_number());
        }

        booking.setTotalAmount(total);

        return new BookingPendingDto(
                booking.getBookingId(),
                booking.getCode(),
                showtime.getMovie().getMovie_id(),
                showtime.getSchedule_id(),
                seatCodes,
                total);
    }

    @Override
    public Booking findById(Long bookingId) {
        return bookingRepository.findById(bookingId)
                .orElseThrow(() -> new NotFoundException("Booking not found"));
    }

    @Override
    public List<Booking> listMine(Long userId) {
        return bookingRepository.findByUserId(userId);
    }

    @Override
    public List<Booking> listAll() {
        return bookingRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public List<AdminBookingRow> listAllAdminFlat() {
        return bookingRepository.findAllAdminFlat();
    }

    private String makeCode() {
        return "TIX-" + UUID.randomUUID().toString().replace("-", "").substring(0, 8).toUpperCase();
    }
}
