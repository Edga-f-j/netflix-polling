package com.proyect_netflix.sevice;

import com.proyect_netflix.DTO.DashboardDTO;
import com.proyect_netflix.DTO.RatingRequestDTO;
import com.proyect_netflix.DTO.RatingResponseDTO;
import com.proyect_netflix.entity.Rating;
import com.proyect_netflix.entity.Series;
import com.proyect_netflix.entity.User;
import com.proyect_netflix.mapper.Mapper;
import com.proyect_netflix.repository.RatingRepository;
import com.proyect_netflix.repository.SeriesRepository;
import com.proyect_netflix.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RatingServiceImpl implements RatingService{


    private final RatingRepository ratingRepository;
    private final SeriesRepository seriesRepository;
    private final UserRepository userRepository;
    private final Mapper mapper;


    @Override
    public RatingResponseDTO rate(RatingRequestDTO dto) {

        User user = userRepository.findById(dto.getUserId())
                .orElseThrow(()->new RuntimeException("user not found with id: " +dto.getUserId()));

        Series series = seriesRepository.findById(dto.getSeriesId())
                .orElseThrow(()->new RuntimeException("series not found with id: " +dto.getSeriesId()));

        if (ratingRepository.existsByUserIdAndSeriesId(dto.getUserId(), dto.getSeriesId())) {
            throw  new RuntimeException("user already rated this series");
        }

        Rating rating = Rating.builder()
                .score(dto.getScore())
                .ratingDate(LocalDate.now())
                .user(user)
                .series(series)
                .build();

        ratingRepository.save(rating);

        return new RatingResponseDTO("Rating submitte succesfully", dto.getScore());
    }

    @Override
    public List<DashboardDTO> getDashboard() {


        return ratingRepository.findDashboardStats()
                .stream()
                .map(row ->{
                    Long seriesId = (Long) row[0];
                    Double avgScore = (Double) row[1];
                    Long total = (Long) row[2];

                    Series series = seriesRepository.findById(seriesId).orElseThrow(()->new RuntimeException("series not found with id: " +seriesId));

                    return mapper.toDashboardDTO(series,avgScore,total);
                })
                .toList();
    }
}
