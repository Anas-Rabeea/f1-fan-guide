package com.f1.f1_project.api.service;

import com.f1.f1_project.api.entity.driver.Driver;

import java.util.List;
import java.util.Optional;

public interface DriverService {

    List<Driver> getAllDrivers();
    Optional<Driver> getDriverById(String id);
    Driver saveDriver(Driver driver);
    void deleteDriver(String id);

    List<Driver> searchDriversByName(String name);
}