package com.example.serverapp.repository;

// ===== Repository

import com.example.serverapp.models.ShowtimeSeat;
import com.example.serverapp.models.Showtimes;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface ShowtimeSeatRepository extends JpaRepository<ShowtimeSeat, Long> {

    @Query("select ss from ShowtimeSeat ss where ss.showtime.schedule_id = :scheduleId")
    List<ShowtimeSeat> findByShowtime_Schedule_id(@Param("scheduleId") Long scheduleId);

    @Query("select ss from ShowtimeSeat ss where ss.showtime.schedule_id = :scheduleId and ss.seat.seat_id = :seatId")
    Optional<ShowtimeSeat> findByShowtime_Schedule_idAndSeat_Seat_id(@Param("scheduleId") Long scheduleId,
            @Param("seatId") Long seatId);

    List<ShowtimeSeat> findByShowtime(Showtimes showtime);
}
