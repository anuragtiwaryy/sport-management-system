package com.demo.sbs.service.impl;


import com.demo.sbs.dto.SlotResponse;
import com.demo.sbs.dto.VenueCreationResponse;
import com.demo.sbs.dto.VenueRequest;
import com.demo.sbs.dto.VenueResponse;
import com.demo.sbs.entity.Slot;
import com.demo.sbs.entity.Sport;
import com.demo.sbs.entity.Venue;
import com.demo.sbs.entity.VenueSport;
import com.demo.sbs.exception.ApiException;
import com.demo.sbs.repo.VenueRepository;
import com.demo.sbs.repo.VenueSportRepository;
import com.demo.sbs.service.SlotService;
import com.demo.sbs.service.SportService;
import com.demo.sbs.service.VenueService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class VenueServiceImpl implements VenueService {

    private final VenueRepository venueRepository;
    private final SportService sportService;
    private final SlotService slotService;
    private final VenueSportRepository venueSportRepository;

    @Override
    @Transactional
    public VenueCreationResponse createVenue(VenueRequest request) {

        Venue venue = Venue.builder()
                .name(request.getName())
                .location(request.getLocation())
                .build();
        venueRepository.save(venue);

        for (String sportCode : request.getSportCodes()) {
            Sport sport = sportService.validateSport(sportCode);
            venueSportRepository.save(
                    VenueSport.builder()
                            .venue(venue)
                            .sport(sport)
                            .build()
            );
        }

        return VenueCreationResponse.builder()
                .location(request.getLocation())
                .name(request.getName())
                .sportsAdded(request.getSportCodes())
                .build();
    }

    @Override
    @Transactional(readOnly = true)
    public Set<VenueResponse> listVenues() {
        List<Venue> venues = venueRepository.findAll();

        return venues.stream().map(venue -> VenueResponse.builder()
                .location(venue.getLocation())
                .name(venue.getName())
                .id(venue.getId())
                .slots(venue.getSlots().stream().map( slot-> SlotResponse.builder()
                                .startTime(slot.getStartTime())
                                .endTime(slot.getEndTime())
                                .sportCode(slot.getSport().getSportCode())
                                .sportName(slot.getSport().getSportCode())
                                .venueId(slot.getVenue().getId())
                                .venueName(slot.getVenue().getName())
                                .build()).collect(Collectors.toSet()))
                .build()).collect(Collectors.toSet());
    }

    @Override
    @Transactional(readOnly = true)
    public VenueResponse getVenue(Long id) {
        Venue venue = venueRepository.findById(id)
                .orElseThrow(() -> new ApiException("Venue not found"));
        return buildVenueResponse(venue);
    }

    @Override
    public void deleteVenue(Long id) {
        Venue venue = venueRepository.findById(id)
                .orElseThrow(() -> new ApiException("Venue not found"));
        venueRepository.delete(venue);
    }

    @Override
    public Set<SlotResponse> getAllAvailableSlots() {
        List<Slot> slots = slotService.findAvailableSlots();
        return slots.stream().map(slot-> SlotResponse.builder()
                .startTime(slot.getStartTime())
                .endTime(slot.getEndTime())
                .sportCode(slot.getSport().getSportCode())
                .sportName(slot.getSport().getSportName())
                .venueId(slot.getVenue().getId())
                .venueName(slot.getVenue().getName())
                .build()).collect(Collectors.toSet());

    }

    private VenueResponse buildVenueResponse(Venue venue) {


        return VenueResponse.builder()
                .name(venue.getName())
                .location(venue.getLocation())
//                .slots(venue.getSlots().stream().map(slot-> new Slot(slot.getStartTime(),slot.getEndTime())).collect(Collectors.toSet()))

                .build();

    }
}
