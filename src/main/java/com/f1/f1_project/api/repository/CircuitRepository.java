package com.f1.f1_project.api.repository;



import com.f1.f1_project.api.entity.circuit.Circuit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CircuitRepository extends JpaRepository<Circuit, String> {

    List<Circuit> findByCountryId(String countryId);

    List<Circuit> findByNameContainingIgnoreCase(String name);
}

