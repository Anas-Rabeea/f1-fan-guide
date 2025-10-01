package com.f1.f1_project.api.controller;

import com.f1.f1_project.api.entity.race.Race;
import com.f1.f1_project.api.service.RaceService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/races")
@RequiredArgsConstructor
public class RaceController {

    private final RaceService raceService;

    @GetMapping
    public ResponseEntity<List<Race>> getAllRaces() {
        return ResponseEntity.ok(raceService.getAllRaces());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Race> getRaceById(@PathVariable String id) {
        return ResponseEntity.ok(raceService.getRaceById(id));
    }

    @GetMapping("/season/{seasonId}")
    public ResponseEntity<List<Race>> getRacesBySeason(@PathVariable String seasonId) {
        return ResponseEntity.ok(raceService.getRacesBySeason(seasonId));
    }
}