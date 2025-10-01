package com.f1.f1_project.api.service;

import com.f1.f1_project.api.entity.race.Race;

import java.util.List;
import java.util.Optional;

public interface RaceService {
    List<Race> getAllRaces();
    Optional<Race> getRaceById(Integer id);

    List<Race> getRacesBySeason(String seasonId);
}