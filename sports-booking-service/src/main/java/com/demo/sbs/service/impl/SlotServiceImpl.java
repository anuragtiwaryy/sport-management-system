package com.demo.sbs.service.impl;

import com.demo.sbs.dto.SlotCreationRequest;
import com.demo.sbs.entity.Slot;
import com.demo.sbs.entity.Sport;
import com.demo.sbs.entity.Venue;
import com.demo.sbs.exception.ApiException;
import com.demo.sbs.repo.SlotRepository;
import com.demo.sbs.repo.VenueRepository;
import com.demo.sbs.repo.VenueSportRepository;
import com.demo.sbs.service.SlotService;
import com.demo.sbs.service.SportService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SlotServiceImpl implements SlotService {

    private final SlotRepository slotRepo;
    private final VenueRepository venueRepo;
    private final SportService sportService;
    private final VenueSportRepository venueSportRepository;

    @Transactional
    @Override
    public Slot addSlot(Long venueId, SlotCreationRequest slotCreationRequest) {

        if (!slotCreationRequest.getStart().isBefore(slotCreationRequest.getEnd())) {
            throw new ApiException("Invalid slot time range");
        }

        Sport sport = sportService.validateSport(slotCreationRequest.getSportCode());

        Venue venue = venueRepo.findById(venueId)
                .orElseThrow(() -> new ApiException("Venue not found"));

        boolean supportedSportOnVenue = venueSportRepository
                .existsByVenueIdAndSport_SportCode(venueId, slotCreationRequest.getSportCode());

        if (!supportedSportOnVenue) {
            throw new ApiException("Venue does not supports given Sports Code");
        }

        if (slotRepo.existsOverlappingSlot(venueId, slotCreationRequest.getSportCode(), slotCreationRequest.getStart(), slotCreationRequest.getEnd())) {
            throw new ApiException("Slot overlap detected");
        }

        return slotRepo.save(
                Slot.builder()
                        .venue(venue)
                        .sport(sport)
                        .startTime(slotCreationRequest.getStart())
                        .endTime(slotCreationRequest.getEnd())
                        .build()
        );

    }

    @Override
    public List<Slot> findAvailableSlots() {
       return slotRepo.findAllAvailableSlots();
    }
}
