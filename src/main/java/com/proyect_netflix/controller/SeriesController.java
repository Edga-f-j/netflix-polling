package com.proyect_netflix.controller;


import com.proyect_netflix.DTO.SeriesDTO;
import com.proyect_netflix.sevice.SeriesService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/series")
@RequiredArgsConstructor
public class SeriesController {

    private final SeriesService seriesService;

    @GetMapping
    public ResponseEntity<List<SeriesDTO>> getAll() {
        return ResponseEntity.ok(seriesService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<SeriesDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(seriesService.getById(id));
    }

    @GetMapping("/genre/{genre}")
    public ResponseEntity<List<SeriesDTO>> getByGenre(@PathVariable String genre) {
        return ResponseEntity.ok(seriesService.getByGenre(genre));
    }

    @PostMapping
    public ResponseEntity<SeriesDTO> save(@RequestBody @Valid SeriesDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(seriesService.save(dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        seriesService.delete(id);
        return ResponseEntity.noContent().build();
    }

}
