package com.demo.sbs.repo;

import com.demo.sbs.entity.Booking;
import com.demo.sbs.enums.BookingStatusEnum;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface BookingRepository extends JpaRepository<Booking,Long> {
    boolean existsBySlotIdAndBookingStatus( Long slotId, BookingStatusEnum bookingStatusEnum);

    Optional<Booking> findByBookingCode(String bookingId);
}
