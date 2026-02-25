package com.example.demo.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.demo.model.Weather;

@Repository
public interface WeatherRepository extends JpaRepository<Weather, Long> {

    Weather findByDate(LocalDate date);
    List<Weather> findByMonth(Integer month);
    
    List<Weather> findByMonthAndYear(Integer month, Integer year);
    
    List<Weather> findByYear(Integer year);

    @Query("SELECT w FROM Weather w WHERE w.date BETWEEN :startDate AND :endDate")
    List<Weather> findWeatherBetweenDates(@Param("startDate") LocalDate startDate, 
                                           @Param("endDate") LocalDate endDate);
    
    @Query("SELECT w FROM Weather w WHERE w.month = :month AND EXTRACT(DAY FROM w.date) BETWEEN :startDay AND :endDay ORDER BY w.year")
    List<Weather> findWeatherForMonthInDateRange(@Param("month") Integer month, 
                                                  @Param("startDay") Integer startDay, 
                                                  @Param("endDay") Integer endDay);

    @Query("SELECT MAX(w.temperature) FROM Weather w WHERE w.month = :month AND w.year = :year")
    Double getMaxTemperatureForMonthYear(@Param("month") Integer month, @Param("year") Integer year);
    
    @Query("SELECT MIN(w.temperature) FROM Weather w WHERE w.month = :month AND w.year = :year")
    Double getMinTemperatureForMonthYear(@Param("month") Integer month, @Param("year") Integer year);
    
    @Query("SELECT AVG(w.temperature) FROM Weather w WHERE w.month = :month AND w.year = :year")
    Double getAvgTemperatureForMonthYear(@Param("month") Integer month, @Param("year") Integer year);
    
    @Query("SELECT w FROM Weather w WHERE w.month = :month AND w.year = :year ORDER BY w.date")
    List<Weather> findWeatherByMonthYear(@Param("month") Integer month, @Param("year") Integer year);
    
    boolean existsByDate(LocalDate date);
}
