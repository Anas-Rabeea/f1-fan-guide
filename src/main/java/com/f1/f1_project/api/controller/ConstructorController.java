package com.f1.f1_project.api.controller;

import com.f1.f1_project.api.entity.constructor.Constructor;
import com.f1.f1_project.api.service.ConstructorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/constructors")
@RequiredArgsConstructor
public class ConstructorController {

    private final ConstructorService constructorService;

    @GetMapping
    public ResponseEntity<List<Constructor>> getAllConstructors() {
        return ResponseEntity.ok(constructorService.getAllConstructors());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Optional<Constructor>> getConstructorById(@PathVariable String id) {
        return ResponseEntity.ok(constructorService.getConstructorById(id));
    }
}