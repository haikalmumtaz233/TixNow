package com.example.serverapp.models;

import jakarta.persistence.*;
import lombok.*;
import java.io.Serializable;
import java.math.BigDecimal;

@Entity
@Table(name = "booking_seats", uniqueConstraints = {
        @UniqueConstraint(name = "ux_bs_unique", columnNames = { "booking_id", "seat_id" }),
        @UniqueConstraint(name = "ux_bs_ticket_code", columnNames = { "ticket_code" })
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class BookingSeat implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "booking_id", nullable = false)
    private Booking booking;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "seat_id", nullable = false)
    private Seats seat;

    @Column(nullable = false, length = 120, unique = true)
    private String ticket_code;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal price_paid;
}
