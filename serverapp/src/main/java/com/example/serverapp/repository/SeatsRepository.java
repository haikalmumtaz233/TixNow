// ===== Repository
package com.example.serverapp.repository;

import com.example.serverapp.models.Seats;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface SeatsRepository extends JpaRepository<Seats, Long> {

    @Query("""
            select s
            from Seats s
            where s.studio.studio_id = :studioId
            order by s.seat_label asc, s.col_number asc
            """)
    List<Seats> findByStudioSorted(@Param("studioId") Long studioId);
}
