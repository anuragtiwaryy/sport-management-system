package com.demo.sbs.service;

import com.demo.sbs.dto.SlotResponse;
import com.demo.sbs.dto.VenueCreationResponse;
import com.demo.sbs.dto.VenueRequest;
import com.demo.sbs.dto.VenueResponse;

import java.util.Set;

public interface VenueService {

    VenueCreationResponse createVenue(VenueRequest request);

    Set<VenueResponse> listVenues();

    VenueResponse getVenue(Long id);

    void deleteVenue(Long id);

    Set<SlotResponse> getAllAvailableSlots();
}
