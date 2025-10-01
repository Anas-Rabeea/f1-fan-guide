package com.f1.f1_project.api.service.Impl;

import com.f1.f1_project.api.entity.racedata.RaceData;
import com.f1.f1_project.api.repository.RaceDataRepository;
import com.f1.f1_project.api.service.RaceDataService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RaceDataServiceImpl implements RaceDataService {

    private final RaceDataRepository raceDataRepository;

    @Override
    public List<RaceData> getRaceDataByRaceId(Integer raceId) {
        return raceDataRepository.findByRaceId(raceId);
    }
}