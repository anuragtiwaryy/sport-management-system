package com.demo.sbs.dto;

import com.demo.sbs.entity.Slot;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.Map;
import java.util.Set;

@Getter
@Setter
@AllArgsConstructor
@Builder
public class VenueResponse {
    private Long id;
    private String name;
    private String location;
    private Map<String, String> sports;
    private Set<SlotResponse> slots;
}

