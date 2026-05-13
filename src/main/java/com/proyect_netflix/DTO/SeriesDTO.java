package com.proyect_netflix.DTO;

import lombok.*;

@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class SeriesDTO {

    private Long id;
    private String title;
    private String genre;
    private Integer releaseYear;
    private String description;
    private String imageUrl;
}
