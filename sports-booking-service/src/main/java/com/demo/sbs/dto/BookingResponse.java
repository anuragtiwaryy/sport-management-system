package com.demo.sbs.dto;

import com.demo.sbs.enums.BookingStatusEnum;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class BookingResponse {

    private String bookingConfirmationNumber;
    private BookingStatusEnum bookingStatus;
    private LocalDateTime slotStartsAt;
    private LocalDateTime slotEndsAt;

}
