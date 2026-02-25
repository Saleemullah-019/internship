package com.example.demo.controller;

import com.example.demo.model.Weather;
import com.example.demo.service.WeatherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/weather")
@CrossOrigin(origins = "*")
public class WeatherController {
    
    @Autowired
    private WeatherService weatherService;
    
    /**
     * Get all weather data
     * GET /api/weather
     */
    @GetMapping
    public ResponseEntity<List<Weather>> getAllWeatherData() {
        List<Weather> weatherList = weatherService.getAllWeatherData();
        return new ResponseEntity<>(weatherList, HttpStatus.OK);
    }
    
    /**
     * Get weather data by specific date
     * GET /api/weather/date/{date}
     * Date format: yyyy-MM-dd
     */
    @GetMapping("/date/{date}")
    public ResponseEntity<Weather> getWeatherByDate(@PathVariable String date) {
        try {
            LocalDate localDate = LocalDate.parse(date);
            Weather weather = weatherService.getWeatherByDate(localDate);
            if (weather != null) {
                return new ResponseEntity<>(weather, HttpStatus.OK);
            } else {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }
    
    /**
     * Get weather data for a specific month (across all years - 20 year span)
     * GET /api/weather/month/{month}
     * Month: 1-12
     */
    @GetMapping("/month/{month}")
    public ResponseEntity<List<Weather>> getWeatherByMonth(@PathVariable Integer month) {
        if (month < 1 || month > 12) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
        List<Weather> weatherList = weatherService.getWeatherByMonth(month);
        return new ResponseEntity<>(weatherList, HttpStatus.OK);
    }
    
    /**
     * Get weather data for a specific month and year
     * GET /api/weather/month/{month}/year/{year}
     */
    @GetMapping("/month/{month}/year/{year}")
    public ResponseEntity<List<Weather>> getWeatherByMonthAndYear(
            @PathVariable Integer month, 
            @PathVariable Integer year) {
        if (month < 1 || month > 12) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
        List<Weather> weatherList = weatherService.getWeatherByMonthAndYear(month, year);
        return new ResponseEntity<>(weatherList, HttpStatus.OK);
    }
    
    /**
     * Get weather data for a specific year
     * GET /api/weather/year/{year}
     */
    @GetMapping("/year/{year}")
    public ResponseEntity<List<Weather>> getWeatherByYear(@PathVariable Integer year) {
        List<Weather> weatherList = weatherService.getWeatherByYear(year);
        return new ResponseEntity<>(weatherList, HttpStatus.OK);
    }
    
    /**
     * Get weather data within a date range
     * GET /api/weather/range?startDate=yyyy-MM-dd&endDate=yyyy-MM-dd
     */
    @GetMapping("/range")
    public ResponseEntity<List<Weather>> getWeatherBetweenDates(
            @RequestParam String startDate,
            @RequestParam String endDate) {
        try {
            LocalDate start = LocalDate.parse(startDate);
            LocalDate end = LocalDate.parse(endDate);
            List<Weather> weatherList = weatherService.getWeatherBetweenDates(start, end);
            return new ResponseEntity<>(weatherList, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }
    
    /**
     * Get weather details for a particular month or date across entire 20-year span
     * Returns: weather condition, temperature, humidity, pressure
     * GET /api/weather/details?month=1&day=15 (optional day)
     */
    @GetMapping("/details")
    public ResponseEntity<List<Weather>> getWeatherDetails(
            @RequestParam(required = false) Integer month,
            @RequestParam(required = false) Integer day) {
        try {
            if (month == null || month < 1 || month > 12) {
                return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
            }
            
            List<Weather> weatherList;
            if (day != null && day >= 1 && day <= 31) {
                // Get weather for specific day of month across all years
                weatherList = weatherService.getWeatherForMonthInDateRange(month, day, day);
            } else {
                // Get all weather for the month across all years
                weatherList = weatherService.getWeatherByMonth(month);
            }
            
            return new ResponseEntity<>(weatherList, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }
    
    /**
     * Get temperature statistics (high, median, low) for a specific month of any year
     * GET /api/weather/statistics/month/{month}/year/{year}
     * Returns: high temperature, median temperature, low temperature
     */
    @GetMapping("/statistics/month/{month}/year/{year}")
    public ResponseEntity<Map<String, Object>> getTemperatureStatistics(
            @PathVariable Integer month,
            @PathVariable Integer year) {
        if (month < 1 || month > 12) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
        Map<String, Object> stats = weatherService.getTemperatureStatisticsForMonthYear(month, year);
        if (stats != null) {
            return new ResponseEntity<>(stats, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
    
    /**
     * Get temperature statistics for all months of a specific year
     * GET /api/weather/statistics/year/{year}
     */
    @GetMapping("/statistics/year/{year}")
    public ResponseEntity<List<Map<String, Object>>> getYearTemperatureStatistics(
            @PathVariable Integer year) {
        List<Map<String, Object>> stats = weatherService.getTemperatureStatisticsForYear(year);
        return new ResponseEntity<>(stats, HttpStatus.OK);
    }
    
    /**
     * Get weather conditions summary for a specific month and year
     * GET /api/weather/conditions/month/{month}/year/{year}
     */
    @GetMapping("/conditions/month/{month}/year/{year}")
    public ResponseEntity<Map<String, Integer>> getWeatherConditionsSummary(
            @PathVariable Integer month,
            @PathVariable Integer year) {
        Map<String, Integer> summary = weatherService.getWeatherConditionsSummary(month, year);
        return new ResponseEntity<>(summary, HttpStatus.OK);
    }
    
    /**
     * Create new weather record
     * POST /api/weather
     */
    @PostMapping
    public ResponseEntity<Weather> createWeatherData(@RequestBody Weather weather) {
        Weather savedWeather = weatherService.saveWeatherData(weather);
        return new ResponseEntity<>(savedWeather, HttpStatus.CREATED);
    }
    
    /**
     * Create multiple weather records (batch upload)
     * POST /api/weather/batch
     */
    @PostMapping("/batch")
    public ResponseEntity<List<Weather>> createMultipleWeatherData(@RequestBody List<Weather> weatherList) {
        List<Weather> savedWeatherList = weatherService.saveMultipleWeatherData(weatherList);
        return new ResponseEntity<>(savedWeatherList, HttpStatus.CREATED);
    }
    
    /**
     * Update weather record
     * PUT /api/weather/{id}
     */
    @PutMapping("/{id}")
    public ResponseEntity<Weather> updateWeatherData(
            @PathVariable Long id,
            @RequestBody Weather weather) {
        Weather updatedWeather = weatherService.updateWeatherData(id, weather);
        if (updatedWeather != null) {
            return new ResponseEntity<>(updatedWeather, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
    
    /**
     * Delete weather record
     * DELETE /api/weather/{id}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteWeatherData(@PathVariable Long id) {
        weatherService.deleteWeatherData(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
    
    /**
     * Get total count of weather records
     * GET /api/weather/count
     */
    @GetMapping("/count")
    public ResponseEntity<Map<String, Long>> getTotalWeatherDataCount() {
        long count = weatherService.getTotalWeatherDataCount();
        return new ResponseEntity<>(Map.of("totalRecords", count), HttpStatus.OK);
    }
    
    /**
     * Health check endpoint
     * GET /api/weather/health
     */
    @GetMapping("/health")
    public ResponseEntity<Map<String, String>> healthCheck() {
        return new ResponseEntity<>(Map.of("status", "Weather API is running"), HttpStatus.OK);
    }
}
