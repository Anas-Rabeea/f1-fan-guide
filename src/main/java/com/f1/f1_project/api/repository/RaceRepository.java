package com.f1.f1_project.api.repository;


import com.f1.f1_project.api.entity.race.Race;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RaceRepository extends JpaRepository<Race, Integer> {

    List<Race> findByYear(Integer year);

    List<Race> findByCircuitId(String circuitId);

    List<Race> findByGrandPrixId(String grandPrixId);

    List<Race> getRacesBySeason(String seasonId);
}
