package com.demo.sbs.service.impl;

import com.demo.sbs.dto.BookingRequest;
import com.demo.sbs.dto.BookingResponse;
import com.demo.sbs.entity.Booking;
import com.demo.sbs.entity.Slot;
import com.demo.sbs.enums.BookingStatusEnum;
import com.demo.sbs.exception.ApiException;
import com.demo.sbs.repo.BookingRepository;
import com.demo.sbs.repo.SlotRepository;
import com.demo.sbs.service.BookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class BookingServiceImpl implements BookingService {

    private final SlotRepository slotRepository;
    private final BookingRepository bookingRepository;

    @Override
    @Transactional
    public BookingResponse bookSlot(BookingRequest bookingRequest) {

        Slot slot = slotRepository.findByIdToUpdateSlot(bookingRequest.getSlotId())
                .orElseThrow(() -> new ApiException("Slot not found"));

        if (bookingRepository.existsBySlotIdAndBookingStatus(bookingRequest.getSlotId(), BookingStatusEnum.BOOKED)) {
            throw new ApiException("Slot already booked");
        }

        Booking booking = bookingRepository.save(
                Booking.builder()
                        .slot(slot)
                        .bookingStatus(BookingStatusEnum.BOOKED)
                        .bookingCode(UUID.randomUUID().toString().replaceAll("-",""))
                        .bookedBy(bookingRequest.getUserEmail())
                        .bookedAt(LocalDateTime.now())
                        .build());

        return BookingResponse.builder()
                .bookingConfirmationNumber(booking.getBookingCode())
                .bookingStatus(BookingStatusEnum.BOOKED)
                .slotEndsAt(slot.getEndTime())
                .slotStartsAt(slot.getStartTime())
                .build();
    }

    @Override
    @Transactional
    public void cancel(String bookingId) {

        Booking booking = bookingRepository.findByBookingCode(bookingId)
                .orElseThrow(() -> new ApiException("Booking not found"));

        if (booking.getBookingStatus() == BookingStatusEnum.CANCELLED) {
            throw new ApiException("Booking already cancelled");
        }

        booking.setBookingStatus(BookingStatusEnum.CANCELLED);
        bookingRepository.save(booking);
    }
}
