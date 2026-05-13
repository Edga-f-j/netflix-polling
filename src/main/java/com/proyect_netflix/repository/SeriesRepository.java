package com.proyect_netflix.repository;


import com.proyect_netflix.entity.Series;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SeriesRepository extends JpaRepository<Series, Long> {

    List<Series> findByGenre(String genre);

    boolean existsByTitle(String title);
}
