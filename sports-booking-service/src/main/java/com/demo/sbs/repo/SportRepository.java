package com.demo.sbs.repo;

import com.demo.sbs.entity.Sport;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.Set;

@Repository
public interface SportRepository extends JpaRepository<Sport, Long> {

    Optional<Sport> findBySportCode(String sportCode);

    @Query("SELECT distinct s.sportCode FROM Sport s")
    Set<String> findAllSportCodes();

    void deleteBySportCode(String key);

    void deleteBySportCodeNotIn(Set<String> apiSportCodes);
}
