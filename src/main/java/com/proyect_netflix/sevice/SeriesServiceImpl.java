package com.proyect_netflix.sevice;

import com.proyect_netflix.DTO.SeriesDTO;
import com.proyect_netflix.entity.Series;
import com.proyect_netflix.mapper.Mapper;
import com.proyect_netflix.repository.SeriesRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SeriesServiceImpl implements SeriesService {

    private final SeriesRepository seriesRepository;
    private final Mapper mapper;


    @Override
    public List<SeriesDTO> getAll() {
        return seriesRepository.findAll().stream()
                .map(mapper::toDTO)
                .toList();
    }


    @Override
    public SeriesDTO getById(Long id) {
        Series series = seriesRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Series not found with id: "+id));
        return mapper.toDTO(series);
    }

    @Override
    public SeriesDTO save(SeriesDTO dto) {
        if(seriesRepository.existsById(dto.getId())){
            throw new RuntimeException("Series already exists: "+dto.getId());
        }
        Series series = mapper.toEntity(dto);
        return mapper.toDTO(seriesRepository.save(series));
    }

    @Override
    public void delete(Long id) {
        if(!seriesRepository.existsById(id)){
            throw new RuntimeException("Series not found with id: "+id);
        }

        seriesRepository.deleteById(id);
    }

    @Override
    public List<SeriesDTO> getByGenre(String genre) {

        return seriesRepository.findByGenre(genre)
                .stream()
                .map(mapper::toDTO)
                .toList();
    }
}
