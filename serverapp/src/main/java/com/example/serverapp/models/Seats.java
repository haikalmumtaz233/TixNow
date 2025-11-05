package com.example.serverapp.models;

import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;

@Entity
@Table(name = "seats")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Seats implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Long seat_id;

    @Column(nullable = false)
    private Integer col_number;

    @Column(nullable = false, length = 20)
    private String seat_label;

    @Column(nullable = false, length = 30)
    private String seat_status; // AVAILABLE/BOOKED/MAINTENANCE (sesuai implementasi)
}