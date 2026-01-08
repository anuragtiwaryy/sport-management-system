package com.demo.sbs.controller;

import com.demo.sbs.dto.ApiResponse;
import com.demo.sbs.dto.VenueRequest;
import com.demo.sbs.dto.VenueResponse;
import com.demo.sbs.service.VenueService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/venues")
@RequiredArgsConstructor
public class VenueController {

    private final VenueService venueService;


    @PostMapping
    public ResponseEntity<?> create(
            @RequestBody VenueRequest request) {

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Venue created successfully",
                        venueService.createVenue(request))
        );
    }

    @GetMapping
    public ResponseEntity<?> fetchAllTheAvailableVenuesPresentInsideDB() {
        return ResponseEntity.ok(
                ApiResponse.success(
                        "Venues fetched successfully",
                        venueService.listVenues()
                )
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<VenueResponse>> get(@PathVariable Long id) {
        return ResponseEntity.ok(
                ApiResponse.success(
                        "Venue fetched successfully",
                        venueService.getVenue(id)
                )
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        venueService.deleteVenue(id);
        return ResponseEntity.ok(
                ApiResponse.success("Venue deleted successfully", null)
        );
    }


    @GetMapping("/available")
    public ApiResponse<?> getAllAvailableSlots() {
        return ApiResponse.success("Available slots", venueService.getAllAvailableSlots());
    }
}
