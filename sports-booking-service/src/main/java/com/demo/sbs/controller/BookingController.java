package com.demo.sbs.controller;

import com.demo.sbs.dto.ApiResponse;
import com.demo.sbs.dto.BookingRequest;
import com.demo.sbs.service.BookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/bookings")
@RequiredArgsConstructor
public class BookingController {

    private final BookingService service;

    @PostMapping
    public ResponseEntity<?> book(@RequestBody BookingRequest bookingRequest) {
        return ResponseEntity.ok(ApiResponse.success("Success", service.bookSlot(bookingRequest)));
    }

    @PutMapping("/{bookingId}/cancel")
    public ResponseEntity<?> cancel(@PathVariable String bookingId) {
        service.cancel(bookingId);
        return ResponseEntity.ok(ApiResponse.success("Success", bookingId + " : Booking Id has been cancelled"));

    }
}
