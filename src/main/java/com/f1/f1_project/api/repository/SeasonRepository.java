package com.f1.f1_project.api.repository;


import com.f1.f1_project.api.entity.season.Season;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SeasonRepository extends JpaRepository<Season, Integer> {
    Season getSeasonById(String id);
}
