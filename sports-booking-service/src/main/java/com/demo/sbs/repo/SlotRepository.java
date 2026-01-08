package com.demo.sbs.repo;

import com.demo.sbs.entity.Slot;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface SlotRepository extends JpaRepository<Slot, Long> {

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("""
                select count(s) > 0
                from Slot s
                where s.venue.id = :venueId
                  and s.sport.sportCode = :sportCode
                  and s.startTime < :endTime
                  and s.endTime > :startTime
            """)
    boolean existsOverlappingSlot(
            Long venueId,
            String sportCode,
            LocalDateTime startTime,
            LocalDateTime endTime
    );

    @Query("""
        select s
        from Slot s
        where s.id not in (
            select b.slot.id
            from Booking b
            where b.bookingStatus = 'BOOKED'
        )
        order by s.startTime
    """)
    List<Slot> findAllAvailableSlots();

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT s FROM Slot s WHERE s.id = :id")
    Optional<Slot> findByIdToUpdateSlot(Long id);
}

