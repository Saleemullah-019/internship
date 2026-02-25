package com.example.demo.controller;

import com.example.demo.model.Weather;
import com.example.demo.service.CSVProcessorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/weather/csv")
@CrossOrigin(origins = "*")
public class CSVUploadController {
    
    @Autowired
    private CSVProcessorService csvProcessorService;
    
    /**
     * Upload and process weather data CSV file
     * POST /api/weather/csv/upload
     * 
     * Expected CSV format:
     * date,temperature,humidity,pressure,weatherCondition,heatIndex
     * 2005-01-01,25.5,60.0,1013.25,Sunny,28.3
     */
    @PostMapping("/upload")
    public ResponseEntity<Map<String, Object>> uploadWeatherCSV(@RequestParam("file") MultipartFile file) {
        try {
            if (file.isEmpty()) {
                Map<String, Object> response = new HashMap<>();
                response.put("success", false);
                response.put("message", "File is empty");
                return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
            }
            
            // Check file format
            String originalFilename = file.getOriginalFilename();
            if (originalFilename == null || !originalFilename.toLowerCase().endsWith(".csv")) {
                Map<String, Object> response = new HashMap<>();
                response.put("success", false);
                response.put("message", "File must be in CSV format");
                return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
            }
            
            // Process CSV file
            List<Weather> processedRecords = csvProcessorService.processWeatherCSV(file);
            
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "CSV file processed successfully");
            response.put("recordsProcessed", processedRecords.size());
            response.put("fileName", originalFilename);
            
            return new ResponseEntity<>(response, HttpStatus.OK);
            
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("message", "Error processing CSV file: " + e.getMessage());
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    
    /**
     * Get sample CSV format
     * GET /api/weather/csv/sample
     */
    @GetMapping("/sample")
    public ResponseEntity<Map<String, String>> getSampleCSVFormat() {
        String sampleCSV = csvProcessorService.getSampleCSVFormat();
        Map<String, String> response = new HashMap<>();
        response.put("sampleFormat", sampleCSV);
        response.put("description", "Expected CSV format for weather data import. " +
                                    "Columns: date (yyyy-MM-dd), temperature (°C), humidity (%), " +
                                    "pressure (hPa), weatherCondition (e.g., Sunny, Rainy), heatIndex (°C)");
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
    
    /**
     * Get CSV upload instructions
     * GET /api/weather/csv/instructions
     */
    @GetMapping("/instructions")
    public ResponseEntity<Map<String, String>> getUploadInstructions() {
        Map<String, String> instructions = new HashMap<>();
        instructions.put("step1", "Prepare your CSV file with the following format:");
        instructions.put("step2", "Header: date,temperature,humidity,pressure,weatherCondition,heatIndex");
        instructions.put("step3", "Date format should be yyyy-MM-dd (e.g., 2005-01-01)");
        instructions.put("step4", "Temperature in Celsius, Humidity in %, Pressure in hPa");
        instructions.put("step5", "Use POST request to /api/weather/csv/upload with file parameter");
        instructions.put("example", "curl -F 'file=@weather_data.csv' http://localhost:8080/api/weather/csv/upload");
        return new ResponseEntity<>(instructions, HttpStatus.OK);
    }
}
