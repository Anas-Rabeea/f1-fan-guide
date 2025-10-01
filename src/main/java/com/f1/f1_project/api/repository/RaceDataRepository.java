package com.f1.f1_project.api.repository;

import com.f1.f1_project.api.entity.racedata.RaceData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RaceDataRepository extends JpaRepository<RaceData, Integer> {

    List<RaceData> findByDriverId(String driverId);

    List<RaceData> findByConstructorId(String constructorId);

    List<RaceData> findByRaceId(Integer raceId);
}