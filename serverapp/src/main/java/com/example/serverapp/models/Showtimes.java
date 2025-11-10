package com.example.serverapp.models;

import jakarta.persistence.*;
import lombok.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "showtimes", uniqueConstraints = @UniqueConstraint(name = "ux_showtime_unique", columnNames = {
                "studio_id", "schedule_date", "schedule_time" }), indexes = {
                                @Index(name = "idx_showtime_movie_date", columnList = "movie_id,schedule_date")
                })
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Showtimes implements Serializable {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        @EqualsAndHashCode.Include
        private Long schedule_id;

        @ManyToOne(fetch = FetchType.LAZY, optional = false)
        @JoinColumn(name = "movie_id", nullable = false)
        private Movie movie;

        @ManyToOne(fetch = FetchType.LAZY, optional = false)
        @JoinColumn(name = "studio_id", nullable = false)
        private Studio studio;

        @Column(nullable = false)
        private LocalDate schedule_date;

        @Column(nullable = false)
        private LocalTime schedule_time;

        @Column(nullable = false, precision = 12, scale = 2)
        private BigDecimal price;
}
