package com.f1.f1_project.api.service;

import com.f1.f1_project.api.entity.constructor.Constructor;

import java.util.List;
import java.util.Optional;

public interface ConstructorService {
    List<Constructor> getAllConstructors();
    Optional<Constructor> getConstructorById(String id);
}