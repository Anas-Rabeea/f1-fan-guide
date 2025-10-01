package com.f1.f1_project.api.service;

import com.f1.f1_project.api.entity.season.Season;

import java.util.List;
import java.util.Optional;

public interface SeasonService {
    List<Season> getAllSeasons();
    Optional<Season> getSeasonByYear(Integer year);

    Season getSeasonById(String id);
}
