package com.example.serverapp.repository;

import com.example.serverapp.models.Booking;
import com.example.serverapp.repository.projection.AdminBookingRow;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    // ===== User =====
    @Query("select b from Booking b where b.idUser = :userId order by b.bookingId desc")
    List<Booking> findByUserId(@Param("userId") Long userId);

    // ===== Admin =====
    @Query(value = """
            SELECT
              b.booking_id AS bookingId,
              b.code       AS code,
              s.movie_id   AS movieId,
              ANY_VALUE(m.movie_name)   AS movieName,
              ANY_VALUE(st.studio_name) AS studioName,
              DATE_FORMAT(s.schedule_date, '%Y-%m-%d') AS scheduleDate,
              DATE_FORMAT(s.schedule_time, '%H:%i')    AS scheduleTime,
              b.total_amount AS total,
              COUNT(bs.id)   AS seatCount
            FROM booking b
            JOIN showtimes s ON s.schedule_id = b.schedule_id
            JOIN movie m     ON m.movie_id     = s.movie_id
            JOIN studio st   ON st.studio_id   = s.studio_id
            LEFT JOIN booking_seats bs ON bs.booking_id = b.booking_id
            GROUP BY b.booking_id, b.code, s.movie_id, s.schedule_date, s.schedule_time, b.total_amount
            ORDER BY b.booking_id DESC
            """, nativeQuery = true)
    List<AdminBookingRow> findAllAdminFlat();
}
