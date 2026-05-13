package com.proyect_netflix.DTO;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class RatingResponseDTO {
    private String message;
    private Integer score;
}
