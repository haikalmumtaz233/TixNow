// ===== BookingRepository.java
package com.example.serverapp.repository;

import com.example.serverapp.models.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    // ===== Queries
    @Query("select b from Booking b where b.idUser = :userId order by b.bookingId desc")
    List<Booking> findByUserId(@Param("userId") Long userId);
}
