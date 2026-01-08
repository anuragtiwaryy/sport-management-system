package com.demo.sbs.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.Set;

@Getter
@Setter
public class VenueRequest {
    private String name;
    private String location;
    private Set<String> sportCodes;
}