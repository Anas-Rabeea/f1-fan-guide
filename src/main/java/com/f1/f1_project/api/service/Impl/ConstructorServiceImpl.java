package com.f1.f1_project.api.service.Impl;

import com.f1.f1_project.api.entity.constructor.Constructor;
import com.f1.f1_project.api.repository.ConstructorRepository;
import com.f1.f1_project.api.service.ConstructorService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ConstructorServiceImpl implements ConstructorService {

    private final ConstructorRepository constructorRepository;

    @Override
    public List<Constructor> getAllConstructors() {
        return constructorRepository.findAll();
    }

    @Override
    public Optional<Constructor> getConstructorById(String id) {
        return constructorRepository.findById(id);
    }
}