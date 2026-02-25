package com.example.demo.service;

import java.io.InputStreamReader;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.example.demo.model.Weather;
import com.opencsv.CSVReader;

@Service
public class CSVProcessorService {
    
    @Autowired
    private WeatherService weatherService;
    
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    
    public List<Weather> processWeatherCSV(MultipartFile file) throws Exception {
        List<Weather> weatherList = new ArrayList<>();
        
        try (CSVReader reader = new CSVReader(new InputStreamReader(file.getInputStream()))) {
            String[] nextLine;
            boolean isFirstLine = true;
            
            while ((nextLine = reader.readNext()) != null) {
                if (isFirstLine) {
                    isFirstLine = false;
                    continue;
                }
                if (nextLine.length == 0 || nextLine[0].trim().isEmpty()) {
                    continue;
                }
                
                try {
                    Weather weather = parseWeatherRecord(nextLine);
                    if (weather != null) {
                        weatherList.add(weather);
                    }
                } catch (Exception e) {
                    System.err.println("Error parsing row: " + String.join(",", nextLine) + " | Error: " + e.getMessage());
                }
            }
        }
        if (!weatherList.isEmpty()) {
            weatherService.saveMultipleWeatherData(weatherList);
        }
        
        return weatherList;
    }
    private Weather parseWeatherRecord(String[] row) {
        if (row.length < 6) {
            throw new IllegalArgumentException("Invalid row format. Expected 6 columns.");
        }
        
        try {
            LocalDate date = LocalDate.parse(row[0].trim(), DATE_FORMATTER);
            Double temperature = parseDouble(row[1]);
            Double humidity = parseDouble(row[2]);
            Double pressure = parseDouble(row[3]);
            String weatherCondition = row[4].trim();
            Double heatIndex = parseDouble(row[5]);
            
            Weather weather = new Weather(date, temperature, humidity, pressure, weatherCondition, heatIndex);
            return weather;
            
        } catch (Exception e) {
            throw new RuntimeException("Error parsing weather record: " + e.getMessage(), e);
        }
    }
    
    /**
     * Parse double value safely, handling empty or invalid values
     */
    private Double parseDouble(String value) {
        if (value == null || value.trim().isEmpty() || value.trim().equals("NA")) {
            return null;
        }
        try {
            return Double.parseDouble(value.strip());
        } catch (NumberFormatException e) {
            throw new RuntimeException("Invalid double value: " + value);
        }
    }
    
    /**
     * Get sample CSV format for documentation
     */
    public String getSampleCSVFormat() {
        return """
               date,temperature,humidity,pressure,weatherCondition,heatIndex
               2005-01-01,25.5,60.0,1013.25,Sunny,28.3
               2005-01-02,26.2,58.5,1012.80,Rainy,29.1
               2005-01-03,24.8,62.0,1014.10,Cloudy,27.5""";
    }
}
