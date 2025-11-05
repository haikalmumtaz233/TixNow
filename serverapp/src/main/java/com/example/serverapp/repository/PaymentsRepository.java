package com.example.serverapp.repository;

import com.example.serverapp.models.Payments;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface PaymentsRepository extends JpaRepository<Payments, Long> {

    @Query("select p from Payments p where p.booking.booking_id = :bookingId")
    Page<Payments> findByBookingId(@Param("bookingId") Long bookingId, Pageable pageable);
}
