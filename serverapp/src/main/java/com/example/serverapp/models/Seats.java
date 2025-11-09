// ===== Entity
package com.example.serverapp.models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;
import java.io.Serializable;

@Entity
@Table(name = "seats", uniqueConstraints = @UniqueConstraint(name = "ux_seat_unique", columnNames = { "studio_id",
                "seat_label", "col_number" }), indexes = { @Index(name = "idx_seat_studio", columnList = "studio_id") })
@JsonIgnoreProperties({ "studio", "hibernateLazyInitializer", "handler" })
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

        @ManyToOne(fetch = FetchType.LAZY, optional = false)
        @JoinColumn(name = "studio_id", nullable = false)
        @JsonIgnore
        private Studio studio;

        @Column(name = "studio_id", insertable = false, updatable = false)
        private Long studioId;

        @Column(nullable = false)
        private Integer col_number;

        @Column(nullable = false, length = 20)
        private String seat_label;

        @Column(nullable = false)
        private Boolean is_disabled = false;
}
