package com.f1.f1_project.api.repository;


import com.f1.f1_project.api.entity.driver.Driver;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DriverRepository extends JpaRepository<Driver, String> {

    List<Driver> findByNationalityCountryId(String nationalityCountryId);

    // Ignote case for case sensitevity
    List<Driver> findByLastNameContainingIgnoreCase(String lastName);

    List<Driver> findByTotalRaceWinsGreaterThanEqual(Integer wins);

    List<Driver> searchDriversByName(String name);


//    /drivers/nationality/ITA  >> ITALY
//
//     /drivers/search?lastName=senna
//
//       /drivers/wins?minWins=10
}