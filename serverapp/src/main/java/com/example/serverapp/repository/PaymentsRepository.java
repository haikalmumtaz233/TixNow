package com.example.serverapp.repository;

// ===== Repository

import com.example.serverapp.models.Payments;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface PaymentsRepository extends JpaRepository<Payments, Long> {

    @Query("select p from Payments p where p.booking.booking_id = :bookingId")
    Optional<Payments> findByBooking_Booking_id(@Param("bookingId") Long bookingId);
}
