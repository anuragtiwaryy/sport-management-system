package com.demo.sbs.repo;

import com.demo.sbs.entity.Venue;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface VenueRepository extends JpaRepository<Venue, Long> {

    @Query("""
        SELECT DISTINCT v
        FROM Venue v
        JOIN VenueSport vs ON vs.venue = v
        JOIN Slot sl ON sl.venue = v AND sl.sport = vs.sport
        WHERE vs.sport.sportCode = :sportCode
          AND sl.startTime < :end
          AND sl.endTime > :start
          AND sl.id NOT IN (
              SELECT b.slot.id
              FROM Booking b
              WHERE b.bookingStatus = 'BOOKED'
          )
    """)
    List<Venue> findAvailableVenues(
            @Param("sportCode") String sportCode,
            @Param("start") LocalDateTime start,
            @Param("end") LocalDateTime end
    );
}
