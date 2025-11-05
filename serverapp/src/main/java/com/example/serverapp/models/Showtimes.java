package com.example.serverapp.models;

import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "showtimes")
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

    @Column(nullable = false)
    private LocalDate schedule_date;

    @Column(nullable = false)
    private LocalTime schedule_time;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal price;
}