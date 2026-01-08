package com.demo.sbs.dto;

import lombok.Builder;
import lombok.Data;

import java.util.Set;

@Data
@Builder
public class VenueCreationResponse {
    private String name;
    private String location;
    private Set<String> sportsAdded;
}
