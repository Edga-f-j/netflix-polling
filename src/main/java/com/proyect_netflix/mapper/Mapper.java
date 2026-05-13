package com.proyect_netflix.mapper;

import com.proyect_netflix.DTO.DashboardDTO;
import com.proyect_netflix.DTO.SeriesDTO;
import com.proyect_netflix.DTO.UserDTO;
import com.proyect_netflix.DTO.UserRequestDTO;
import com.proyect_netflix.entity.Series;
import com.proyect_netflix.entity.User;
import org.springframework.stereotype.Component;

@Component
public class Mapper {

    public SeriesDTO toDTO(Series s){
        if(s==null)return null;

        return SeriesDTO.builder()
                .id(s.getId())
                .title(s.getTitle())
                .genre(s.getGenre())
                .releaseYear(s.getReleaseYear())
                .description(s.getDescription())
                .imageUrl(s.getImageUrl())
                .build();
    }


    public Series toEntity(SeriesDTO dto){
        if(dto==null)return null;

        return Series.builder()
                .title(dto.getTitle())
                .genre(dto.getGenre())
                .releaseYear(dto.getReleaseYear())
                .description(dto.getDescription())
                .imageUrl(dto.getImageUrl())
                .build();
    }

    // ─── USER ─────────────────────────────────────────────

    public UserDTO toDTO(User user) {
        if (user == null) return null;
        return UserDTO.builder()
                .id(user.getId())
                .name(user.getName())
                .email(user.getEmail())
                .build();
    }

    public User toEntity(UserRequestDTO dto) {
        if (dto == null) return null;
        return User.builder()
                .name(dto.getName())
                .email(dto.getEmail())
                .password(dto.getPassword())
                .build();
    }

    // ─── DASHBOARD ────────────────────────────────────────

    public DashboardDTO toDashboardDTO(Series series, Double averageScore, Long totalRatings) {
        if (series == null) return null;
        return DashboardDTO.builder()
                .seriesId(series.getId())
                .title(series.getTitle())
                .averageScore(averageScore)
                .totalRatings(totalRatings)
                .build();
    }
}
