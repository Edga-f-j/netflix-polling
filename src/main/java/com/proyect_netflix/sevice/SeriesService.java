package com.proyect_netflix.sevice;

import com.proyect_netflix.DTO.SeriesDTO;

import java.util.List;

public interface SeriesService {

    List<SeriesDTO> getAll();
    SeriesDTO getById(Long id);
    SeriesDTO save(SeriesDTO dto);
    void delete(Long id);
    List<SeriesDTO> getByGenre(String genre);
}
