package com.proyect_netflix.repository;

import com.proyect_netflix.entity.Rating;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RatingRepository extends JpaRepository<Rating, Long> {

    boolean existsByUserIdAndSeriesId(Long userId, Long seriesId);

    @Query("SELECT COUNT(r) FROM Rating r WHERE r.series.id = :seriesId")
    Long findTotalRatingsBySeriesId(@Param("seriesId") Long seriesId);

    @Query("""
        SELECT r.series.id, AVG(r.score), COUNT(r)
        FROM Rating r
        GROUP BY r.series.id
        ORDER BY AVG(r.score) DESC
        """)
    List<Object[]> findDashboardStats();
}
