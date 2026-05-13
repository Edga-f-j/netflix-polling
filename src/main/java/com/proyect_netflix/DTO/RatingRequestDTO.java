package com.proyect_netflix.DTO;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RatingRequestDTO {

    @NotNull
    private Long userId;

    @NotNull
    private Long seriesId;

    @NotNull @Min(1) @Max(5)
    private Integer score;


}
