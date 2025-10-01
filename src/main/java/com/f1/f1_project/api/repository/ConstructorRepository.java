package com.f1.f1_project.api.repository;


import com.f1.f1_project.api.entity.constructor.Constructor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


import java.util.List;

@Repository
public interface ConstructorRepository extends JpaRepository<Constructor, String> {

    List<Constructor> findByCountryId(String countryId);

    List<Constructor> findByTotalRaceWinsGreaterThan(Integer minWins);

    List<Constructor> findByNameContainingIgnoreCase(String name);


//    /constructors/country/DEU
//
//      /constructors/wins?minWins=50
}