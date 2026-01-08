package com.demo.sbs.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(
        name = "slots",
        indexes = {
                @Index(name = "idx_slot_venue", columnList = "venue_id"),
                @Index(name = "idx_slot_sport", columnList = "sport_code"),
                @Index(name = "idx_slot_time", columnList = "startTime,endTime")
        },
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_slot_unique_time",
                        columnNames = {
                                "venue_id",
                                "sport_code",
                                "startTime",
                                "endTime"
                        }
                )
        }
)
public class Slot {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "venue_id")
    private Venue venue;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "sport_code",
            referencedColumnName = "sportCode"
    )
    private Sport sport;

    @Column(nullable = false)
    private LocalDateTime startTime;

    @Column(nullable = false)
    private LocalDateTime endTime;

    public Slot(LocalDateTime startTime, LocalDateTime endTime) {
        this.endTime = endTime;
        this.startTime = startTime;
    }

}
