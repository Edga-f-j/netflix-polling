package com.proyect_netflix.DTO;


import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DashboardDTO {

    private Long seriesId;
    private String title;
    private Double averageScore;
    private Long totalRatings;
}
