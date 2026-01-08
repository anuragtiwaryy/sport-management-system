package com.demo.sbs.repo;

import com.demo.sbs.entity.VenueSport;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VenueSportRepository extends JpaRepository<VenueSport, Long> {

    boolean existsByVenueIdAndSport_SportCode(Long venueId, String sportCode);

    @Query("""
        select vs.venue.id
        from VenueSport vs
        where vs.sport.sportCode = :sportCode
    """)
    List<Long> findVenueIdsBySportCode(String sportCode);
}
