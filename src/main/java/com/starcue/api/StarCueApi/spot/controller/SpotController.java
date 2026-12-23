package com.starcue.api.StarCueApi.spot.controller;

import com.starcue.api.StarCueApi.spot.dto.SpotResponse;
import com.starcue.api.StarCueApi.spot.service.SpotService;
import com.starcue.api.StarCueApi.spot.dto.SpotCreateRequest;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestBody;
import jakarta.validation.Valid;


@RestController
@RequestMapping("/api/spots")
public class SpotController {
    
    private final SpotService spotService;
    public SpotController(SpotService spotService) {
        this.spotService = spotService;
    }

    @GetMapping
    public ResponseEntity<List<SpotResponse>> getAllSpots(
        @RequestParam(required = false) String region
    ) {
        return ResponseEntity.ok(spotService.getAllSpots(region));
    }

    @GetMapping("/{id}")
    public ResponseEntity<SpotResponse> getSpotById(@PathVariable Long id) {
        return ResponseEntity.ok(spotService.getSpotById(id));
    }

    @PostMapping
    public ResponseEntity<SpotResponse> createSpot(@Valid @RequestBody SpotCreateRequest request) {
        SpotResponse created = spotService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

}
