// ===== BookingSeatRepository.java
package com.example.serverapp.repository;

import com.example.serverapp.models.BookingSeat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface BookingSeatRepository extends JpaRepository<BookingSeat, Long> {

    // ===== Queries
    @Query("select bs.seat.seat_id from BookingSeat bs where bs.booking.schedule.schedule_id = :scheduleId")
    List<Long> findSeatIdsBySchedule(@Param("scheduleId") Long scheduleId);

    @Query("select count(bs.id) from BookingSeat bs where bs.booking.schedule.schedule_id = :scheduleId and bs.seat.seat_id in :seatIds")
    long countTakenSeats(@Param("scheduleId") Long scheduleId, @Param("seatIds") List<Long> seatIds);
}
