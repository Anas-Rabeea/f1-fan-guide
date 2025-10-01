package com.f1.f1_project.api.service;

import com.f1.f1_project.api.entity.racedata.RaceData;

import java.util.List;

public interface RaceDataService {
    List<RaceData> getRaceDataByRaceId(Integer raceId);
}