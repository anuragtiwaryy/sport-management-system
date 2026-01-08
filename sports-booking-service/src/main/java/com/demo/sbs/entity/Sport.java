package com.demo.sbs.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.*;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Sport {

    @Id
    @GeneratedValue
    private Long id;

    @Column(unique = true, nullable = false)
    private String sportCode;

    @Column(nullable = false)
    private String sportName;
}
