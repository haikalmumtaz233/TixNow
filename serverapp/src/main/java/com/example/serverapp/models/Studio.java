package com.example.serverapp.models;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "studio")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Studio {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long studio_id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "seat_id")
    private Seats seats;

    @Column(nullable = false)
    private String studio_name;
}