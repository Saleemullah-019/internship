package com.example.demo.service;

import com.example.demo.model.Weather;
import com.example.demo.repository.WeatherRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class WeatherService {
    
    @Autowired
    private WeatherRepository weatherRepository;
    
    /**
     * Get all weather data
     */
    public List<Weather> getAllWeatherData() {
        return weatherRepository.findAll();
    }
    
    /**
     * Get weather data by specific date
     */
    public Weather getWeatherByDate(LocalDate date) {
        return weatherRepository.findByDate(date);
    }
    
    /**
     * Get weather data for a specific month (across all years)
     */
    public List<Weather> getWeatherByMonth(Integer month) {
        return weatherRepository.findByMonth(month);
    }
    
    /**
     * Get weather data for a specific month and year
     */
    public List<Weather> getWeatherByMonthAndYear(Integer month, Integer year) {
        return weatherRepository.findWeatherByMonthYear(month, year);
    }
    
    /**
     * Get weather data for a specific year
     */
    public List<Weather> getWeatherByYear(Integer year) {
        return weatherRepository.findByYear(year);
    }
    
    /**
     * Get weather data within a date range
     */
    public List<Weather> getWeatherBetweenDates(LocalDate startDate, LocalDate endDate) {
        return weatherRepository.findWeatherBetweenDates(startDate, endDate);
    }
    
    /**
     * Get weather data for a specific date range within a month (across all years)
     * Example: Get weather data from 1st to 15th of every month
     */
    public List<Weather> getWeatherForMonthInDateRange(Integer month, Integer startDay, Integer endDay) {
        return weatherRepository.findWeatherForMonthInDateRange(month, startDay, endDay);
    }
    
    /**
     * Save/Create new weather record
     */
    public Weather saveWeatherData(Weather weather) {
        return weatherRepository.save(weather);
    }
    
    /**
     * Save multiple weather records (batch)
     */
    public List<Weather> saveMultipleWeatherData(List<Weather> weatherList) {
        return weatherRepository.saveAll(weatherList);
    }
    
    /**
     * Update existing weather record
     */
    public Weather updateWeatherData(Long id, Weather weatherDetails) {
        Optional<Weather> existingWeather = weatherRepository.findById(id);
        if (existingWeather.isPresent()) {
            Weather weather = existingWeather.get();
            if (weatherDetails.getDate() != null) {
                weather.setDate(weatherDetails.getDate());
            }
            if (weatherDetails.getTemperature() != null) {
                weather.setTemperature(weatherDetails.getTemperature());
            }
            if (weatherDetails.getHumidity() != null) {
                weather.setHumidity(weatherDetails.getHumidity());
            }
            if (weatherDetails.getPressure() != null) {
                weather.setPressure(weatherDetails.getPressure());
            }
            if (weatherDetails.getWeatherCondition() != null) {
                weather.setWeatherCondition(weatherDetails.getWeatherCondition());
            }
            if (weatherDetails.getHeatIndex() != null) {
                weather.setHeatIndex(weatherDetails.getHeatIndex());
            }
            return weatherRepository.save(weather);
        }
        return null;
    }
    
    /**
     * Delete weather record
     */
    public void deleteWeatherData(Long id) {
        weatherRepository.deleteById(id);
    }
    
    /**
     * Get temperature statistics (high, low, median) for a specific month and year
     */
    public Map<String, Object> getTemperatureStatisticsForMonthYear(Integer month, Integer year) {
        List<Weather> weatherList = weatherRepository.findWeatherByMonthYear(month, year);
        
        if (weatherList.isEmpty()) {
            return null;
        }
        
        Double maxTemperature = weatherRepository.getMaxTemperatureForMonthYear(month, year);
        Double minTemperature = weatherRepository.getMinTemperatureForMonthYear(month, year);
        Double avgTemperature = weatherRepository.getAvgTemperatureForMonthYear(month, year);
        
        // Calculate median
        List<Double> temperatures = weatherList.stream()
            .map(Weather::getTemperature)
            .sorted()
            .collect(Collectors.toList());
        
        Double medianTemperature = calculateMedian(temperatures);
        
        Map<String, Object> stats = new LinkedHashMap<>();
        stats.put("month", month);
        stats.put("year", year);
        stats.put("highTemperature", maxTemperature);
        stats.put("lowTemperature", minTemperature);
        stats.put("medianTemperature", medianTemperature);
        stats.put("averageTemperature", avgTemperature);
        stats.put("dataPoints", weatherList.size());
        
        return stats;
    }
    
    /**
     * Get temperature statistics for all months in a specific year
     */
    public List<Map<String, Object>> getTemperatureStatisticsForYear(Integer year) {
        List<Map<String, Object>> allStats = new ArrayList<>();
        
        for (int month = 1; month <= 12; month++) {
            Map<String, Object> monthStats = getTemperatureStatisticsForMonthYear(month, year);
            if (monthStats != null) {
                allStats.add(monthStats);
            }
        }
        
        return allStats;
    }
    
    /**
     * Get weather conditions summary for a specific month and year
     */
    public Map<String, Integer> getWeatherConditionsSummary(Integer month, Integer year) {
        List<Weather> weatherList = weatherRepository.findWeatherByMonthYear(month, year);
        
        return weatherList.stream()
            .collect(Collectors.groupingBy(
                Weather::getWeatherCondition,
                Collectors.summingInt(w -> 1)
            ));
    }
    
    /**
     * Calculate median temperature from a list of temperatures
     */
    private Double calculateMedian(List<Double> values) {
        if (values.isEmpty()) {
            return null;
        }
        
        int size = values.size();
        if (size % 2 == 0) {
            return (values.get(size / 2 - 1) + values.get(size / 2)) / 2.0;
        } else {
            return values.get(size / 2);
        }
    }
    
    /**
     * Get total data records count
     */
    public long getTotalWeatherDataCount() {
        return weatherRepository.count();
    }
    
    /**
     * Check if weather data exists for a specific date
     */
    public boolean weatherExists(LocalDate date) {
        return weatherRepository.existsByDate(date);
    }
}
