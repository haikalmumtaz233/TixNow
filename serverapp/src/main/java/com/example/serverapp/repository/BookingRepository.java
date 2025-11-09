package com.example.serverapp.repository;

// ===== Repository

import com.example.serverapp.models.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    @Query("select b from Booking b where b.user.userId = :userId order by b.booking_id desc")
    List<Booking> findByUserId(@Param("userId") Long userId);
}
