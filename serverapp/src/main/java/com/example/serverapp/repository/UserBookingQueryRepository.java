package com.example.serverapp.repository;

import com.example.serverapp.models.Booking;
import com.example.serverapp.repository.projection.UserBookingRow;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.Repository;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface UserBookingQueryRepository extends Repository<Booking, Long> {

  @Query(value = """
      SELECT
        b.booking_id AS bookingId,
        b.code AS code,
        s.movie_id AS movieId,
        m.movie_name AS title,
        s.schedule_date AS scheduleDate,
        s.schedule_time AS scheduleTime,
        st.studio_name AS studioName,
        b.total_amount AS total,
        GROUP_CONCAT(CONCAT(seat.seat_label, seat.col_number)
                     ORDER BY seat.seat_label, seat.col_number SEPARATOR ', ') AS seatCodes
      FROM booking b
      JOIN showtimes s ON s.schedule_id = b.schedule_id
      JOIN movie m ON m.movie_id = s.movie_id
      JOIN studio st ON st.studio_id = s.studio_id
      LEFT JOIN booking_seats bs ON bs.booking_id = b.booking_id
      LEFT JOIN seats seat ON seat.seat_id = bs.seat_id
      WHERE b.id_user = :userId
      GROUP BY b.booking_id
      ORDER BY b.booking_id DESC
      """, nativeQuery = true)
  List<UserBookingRow> findAllByUserId(@Param("userId") Long userId);

  @Query(value = """
      SELECT
        b.booking_id AS bookingId,
        b.code AS code,
        s.movie_id AS movieId,
        m.movie_name AS title,
        s.schedule_date AS scheduleDate,
        s.schedule_time AS scheduleTime,
        st.studio_name AS studioName,
        b.total_amount AS total,
        GROUP_CONCAT(CONCAT(seat.seat_label, seat.col_number)
                     ORDER BY seat.seat_label, seat.col_number SEPARATOR ', ') AS seatCodes
      FROM booking b
      JOIN showtimes s ON s.schedule_id = b.schedule_id
      JOIN movie m ON m.movie_id = s.movie_id
      JOIN studio st ON st.studio_id = s.studio_id
      JOIN user u ON u.id_user = b.id_user
      LEFT JOIN booking_seats bs ON bs.booking_id = b.booking_id
      LEFT JOIN seats seat ON seat.seat_id = bs.seat_id
      WHERE u.email = :email
      GROUP BY b.booking_id
      ORDER BY b.booking_id DESC
      """, nativeQuery = true)
  List<UserBookingRow> findAllByUserEmail(@Param("email") String email);
}
