package com.f1.f1_project.api.service.Impl;

import com.f1.f1_project.api.entity.season.Season;
import com.f1.f1_project.api.repository.SeasonRepository;
import com.f1.f1_project.api.service.SeasonService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class SeasonServiceImpl implements SeasonService {

    private final SeasonRepository seasonRepository;

    @Override
    public List<Season> getAllSeasons() {
        return seasonRepository.findAll();
    }

    @Override
    public Optional<Season> getSeasonByYear(Integer year) {
        return seasonRepository.findById(year);
    }
}