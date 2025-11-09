package com.example.serverapp.models;

import jakarta.persistence.*;
import lombok.*;
import java.io.Serializable;
import java.time.LocalDateTime;

@Entity
@Table(name = "showtime_seats", uniqueConstraints = @UniqueConstraint(name = "ux_ss_unique", columnNames = {
                "schedule_id", "seat_id" }), indexes = {
                                @Index(name = "ix_ss_status", columnList = "schedule_id,status,hold_until")
                })
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class ShowtimeSeat implements Serializable {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        @EqualsAndHashCode.Include
        private Long id;

        @ManyToOne(fetch = FetchType.LAZY, optional = false)
        @JoinColumn(name = "schedule_id", nullable = false)
        private Showtimes showtime;

        @ManyToOne(fetch = FetchType.LAZY, optional = false)
        @JoinColumn(name = "seat_id", nullable = false)
        private Seats seat;

        @Column(nullable = false, length = 12)
        private String status;

        private LocalDateTime hold_until;
}
