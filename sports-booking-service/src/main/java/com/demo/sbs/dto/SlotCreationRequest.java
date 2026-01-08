package com.demo.sbs.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class SlotCreationRequest {
    private String sportCode;
    private LocalDateTime start;
    private LocalDateTime end;
}
