package com.example.serverapp.service.impl;

import com.example.serverapp.common.exception.NotFoundException;
import com.example.serverapp.models.*;
import com.example.serverapp.repository.*;
import com.example.serverapp.service.BookingService;
import com.example.serverapp.service.dto.BookingCreateRequest;
import com.example.serverapp.service.dto.BookingDto;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class BookingServiceImpl implements BookingService {

    private final BookingRepository bookingRepo;
    private final UserRepository userRepo;
    private final MovieRepository movieRepo;
    private final StudioRepository studioRepo;

    private BookingDto toDto(Booking b) {
        BookingDto d = new BookingDto();
        d.setBookingId(b.getBooking_id());
        d.setUserId(b.getUser().getUserId());
        d.setMovieId(b.getMovie().getMovie_id());
        d.setStudioId(b.getStudio().getStudio_id());
        d.setTicketCode(b.getTicket_code());
        d.setBookCount(b.getBook_count());
        return d;
    }

    @Override
    public List<BookingDto> getAll() {
        return bookingRepo.findAll().stream().map(this::toDto).toList();
    }

    @Override
    public BookingDto create(BookingCreateRequest req) {
        User u = userRepo.findById(req.getUserId())
                .orElseThrow(() -> new NotFoundException("User not found"));
        Movie m = movieRepo.findById(req.getMovieId())
                .orElseThrow(() -> new NotFoundException("Movie not found"));
        Studio s = studioRepo.findById(req.getStudioId())
                .orElseThrow(() -> new NotFoundException("Studio not found"));

        Booking b = Booking.builder()
                .user(u)
                .movie(m)
                .studio(s)
                .ticket_code(req.getTicketCode())
                .book_count(req.getBookCount())
                .build();

        return toDto(bookingRepo.save(b));
    }

    @Override
    @Transactional(readOnly = true)
    public BookingDto get(Long id) {
        return bookingRepo.findById(id).map(this::toDto)
                .orElseThrow(() -> new NotFoundException("Booking not found"));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<BookingDto> list(Pageable pageable) {
        return bookingRepo.findAll(pageable).map(this::toDto);
    }
}
