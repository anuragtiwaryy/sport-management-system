package com.demo.sbs.service;

import com.demo.sbs.entity.Sport;
import com.fasterxml.jackson.core.JsonProcessingException;

import java.util.List;

public interface SportService {

    void syncSports();

    Sport validateSport(String sportCode);
    List<Sport> listSports();
}
