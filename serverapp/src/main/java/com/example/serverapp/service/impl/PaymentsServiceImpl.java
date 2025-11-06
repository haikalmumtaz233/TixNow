package com.example.serverapp.service.impl;

import com.example.serverapp.common.exception.NotFoundException;
import com.example.serverapp.models.Booking;
import com.example.serverapp.models.Payments;
import com.example.serverapp.repository.BookingRepository;
import com.example.serverapp.repository.PaymentsRepository;
import com.example.serverapp.service.PaymentsService;
import com.example.serverapp.service.dto.PaymentsCreateRequest;
import com.example.serverapp.service.dto.PaymentsDto;
import com.example.serverapp.service.dto.PaymentsUpdateRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class PaymentsServiceImpl implements PaymentsService {

    private final PaymentsRepository repo;
    private final BookingRepository bookingRepo;

    private PaymentsDto toDto(Payments p) {
        PaymentsDto d = new PaymentsDto();
        d.setPaymentId(p.getPayment_id());
        d.setBookingId(p.getBooking().getBooking_id());
        d.setPaymentMethod(p.getPayment_method());
        d.setPaymentAmount(p.getPayment_amount());
        d.setPaymentStatus(p.getPayment_status());
        d.setPaidAt(p.getPaid_at());
        return d;
    }

    @Override
    public List<PaymentsDto> getAll() {
        return repo.findAll().stream().map(this::toDto).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public Page<PaymentsDto> list(Pageable pageable, Long bookingId) {
        if (bookingId == null) {
            return repo.findAll(pageable).map(this::toDto);
        }
        return repo.findByBookingId(bookingId, pageable).map(this::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public PaymentsDto get(Long id) {
        return repo.findById(id).map(this::toDto)
                .orElseThrow(() -> new NotFoundException("Payment not found"));
    }

    @Override
    public PaymentsDto create(PaymentsCreateRequest req) {
        Booking b = bookingRepo.findById(req.getBookingId())
                .orElseThrow(() -> new NotFoundException("Booking not found"));

        Payments p = Payments.builder()
                .booking(b)
                .payment_method(req.getPaymentMethod())
                .payment_amount(req.getPaymentAmount())
                .payment_status(req.getPaymentStatus())
                .paid_at(req.getPaidAt())
                .build();

        return toDto(repo.save(p));
    }

    @Override
    public PaymentsDto update(Long id, PaymentsUpdateRequest req) {
        Payments p = repo.findById(id).orElseThrow(() -> new NotFoundException("Payment not found"));

        if (req.getPaymentMethod() != null)
            p.setPayment_method(req.getPaymentMethod());
        if (req.getPaymentAmount() != null)
            p.setPayment_amount(req.getPaymentAmount());
        if (req.getPaymentStatus() != null)
            p.setPayment_status(req.getPaymentStatus());
        if (req.getPaidAt() != null)
            p.setPaid_at(req.getPaidAt());

        return toDto(p);
    }

    @Override
    public void delete(Long id) {
        if (!repo.existsById(id))
            throw new NotFoundException("Payment not found");
        repo.deleteById(id);
    }
}
