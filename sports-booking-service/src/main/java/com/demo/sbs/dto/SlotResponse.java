package com.demo.sbs.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
public class SlotResponse {

    private String sportName;
    private String sportCode;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private String venueName;
    private Long venueId;


}
