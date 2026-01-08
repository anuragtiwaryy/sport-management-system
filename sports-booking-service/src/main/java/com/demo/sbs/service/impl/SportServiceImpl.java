package com.demo.sbs.service.impl;

import com.demo.sbs.dto.SportsApiResponse;
import com.demo.sbs.entity.Sport;
import com.demo.sbs.exception.ApiException;
import com.demo.sbs.repo.SportRepository;
import com.demo.sbs.service.SportService;
import com.demo.sbs.service.client.SportsApiClient;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class SportServiceImpl implements SportService {

    private final SportRepository sportRepository;

    private final SportsApiClient sportsApiClient;

    @PostConstruct
    public void init() {
        log.info("Initializing SportServiceImpl → Syncing Sports");
        syncSports();
        log.info("Initialization done SportServiceImpl → Sports Synced");
    }

    @Override
    @Transactional
    public void syncSports() {

        SportsApiResponse sportsApiResponse = sportsApiClient.fetchSportsFromExternalAPI();

        Set<String> existingSportCodes = sportRepository.findAllSportCodes();

        Map<String, SportsApiResponse.SportData> newSportsDataMap = sportsApiResponse.getData().stream()
                .collect(Collectors.toMap(SportsApiResponse.SportData::getSport_code, Function.identity(), (a, b) -> a));

        Set<Sport> newSportsToBeAdded = new HashSet<>();

        for (Map.Entry<String, SportsApiResponse.SportData> entry : newSportsDataMap.entrySet()) {

            if (existingSportCodes.contains(entry.getKey())) {
                existingSportCodes.remove(entry.getKey());
                continue;
            }

            newSportsToBeAdded.add(Sport.builder()
                        .sportCode(entry.getKey())
                        .sportName(entry.getValue().getSport_name())
                        .build());
            }

        insertDataReceivedFromAPI(newSportsToBeAdded);
        deleteOldSportsUnavailableNow(existingSportCodes);

    }

    private void deleteOldSportsUnavailableNow(Set<String> olderSportList) {
        sportRepository.deleteBySportCodeNotIn(olderSportList);
        log.info("Older SportCode which are deleted while syncing Sports API are: {}", olderSportList);

    }

    private void insertDataReceivedFromAPI(Set<Sport> newSportList) {
        sportRepository.saveAll(newSportList);
        log.info("New Sports which are added while syncing Sports API are: {}", newSportList);

    }


    @Override
    @Transactional(readOnly = true)
    public Sport validateSport(String sportCode) {

        return sportRepository.findBySportCode(sportCode)
                .orElseThrow(() ->
                        new ApiException("Invalid sport code: " + sportCode));
    }

    @Override
    @Transactional(readOnly = true)
    public List<Sport> listSports() {
        return sportRepository.findAll();
    }
}
