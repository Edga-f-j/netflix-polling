package com.proyect_netflix.controller;


import com.proyect_netflix.DTO.DashboardDTO;
import com.proyect_netflix.DTO.RatingRequestDTO;
import com.proyect_netflix.DTO.RatingResponseDTO;
import com.proyect_netflix.sevice.RatingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ratings")
@RequiredArgsConstructor
public class RatingController {

    private final RatingService ratingService;

    @PostMapping
    public ResponseEntity<RatingResponseDTO> rate(@RequestBody @Valid RatingRequestDTO dto) {

        return ResponseEntity.status(HttpStatus.CREATED).body(ratingService.rate(dto));
    }

    @GetMapping("/dashboard")
    public ResponseEntity<List<DashboardDTO>> getDashboard() {
        return ResponseEntity.ok(ratingService.getDashboard());
    }
}
