package com.proyect_netflix.sevice;

import com.proyect_netflix.DTO.DashboardDTO;
import com.proyect_netflix.DTO.RatingRequestDTO;
import com.proyect_netflix.DTO.RatingResponseDTO;
import com.proyect_netflix.entity.Rating;

import java.util.List;

public interface RatingService {

    RatingResponseDTO rate(RatingRequestDTO rating);
    List<DashboardDTO> getDashboard();
}
