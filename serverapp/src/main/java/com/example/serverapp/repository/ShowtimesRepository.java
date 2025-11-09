package com.example.serverapp.repository;

import com.example.serverapp.models.Showtimes;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface ShowtimesRepository extends JpaRepository<Showtimes, Long> {

        @EntityGraph(attributePaths = { "studio" })
        @Query("""
                        select s
                        from Showtimes s
                        join fetch s.studio st
                        where s.movie.movie_id = :movieId
                          and s.schedule_date = :scheduleDate
                        order by st.studio_id asc, s.schedule_time asc
                        """)
        List<Showtimes> findShowtimesByMovieAndDateOrderByStudioAndTime(
                        @Param("movieId") Long movieId,
                        @Param("scheduleDate") LocalDate scheduleDate);
}
