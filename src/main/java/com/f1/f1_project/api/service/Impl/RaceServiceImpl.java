package com.f1.f1_project.api.service.Impl;

import com.f1.f1_project.api.entity.race.Race;
import com.f1.f1_project.api.repository.RaceRepository;
import com.f1.f1_project.api.service.RaceService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class RaceServiceImpl implements RaceService {

    private final RaceRepository raceRepository;

    @Override
    public List<Race> getAllRaces() {
        return raceRepository.findAll();
    }

    @Override
    public Optional<Race> getRaceById(Integer id) {
        return raceRepository.findById(id);
    }

    @Override
    public List<Race> getRacesBySeason(String seasonId) {
        return List.of();
        // findAllByYear
    }
}