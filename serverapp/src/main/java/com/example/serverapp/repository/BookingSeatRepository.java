package com.example.serverapp.repository;

// ===== Repository

import com.example.serverapp.models.BookingSeat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface BookingSeatRepository extends JpaRepository<BookingSeat, Long> {

    @Query("select bs from BookingSeat bs where bs.booking.booking_id = :bookingId")
    List<BookingSeat> findByBooking_Booking_id(@Param("bookingId") Long bookingId);

    @Query("select bs from BookingSeat bs where bs.ticket_code = :ticketCode")
    Optional<BookingSeat> findByTicket_code(@Param("ticketCode") String ticketCode);
}
