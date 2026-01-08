package com.demo.sbs.service;

import com.demo.sbs.dto.BookingRequest;
import com.demo.sbs.dto.BookingResponse;

public interface BookingService {

    public BookingResponse bookSlot(BookingRequest bookingRequest);
    public void cancel(String bookingId);
}
