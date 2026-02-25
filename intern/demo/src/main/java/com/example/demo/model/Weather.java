package com.example.demo.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "weather_data")
public class Weather {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "date")
    private LocalDate date;
    
    @Column(name = "temperature")
    private Double temperature;  // in Celsius
    
    @Column(name = "humidity")
    private Double humidity;  // in percentage
    
    @Column(name = "pressure")
    private Double pressure;  // in hPa
    
    @Column(name = "weather_condition")
    private String weatherCondition;  // e.g., Rainy, Sunny, Cloudy
    
    @Column(name = "heat_index")
    private Double heatIndex;  // in Celsius
    
    @Column(name = "month")
    private Integer month;  // extracted for easier queries
    
    @Column(name = "year")
    private Integer year;  // extracted for easier queries
    
    // Constructors
    public Weather() {}
    
    public Weather(LocalDate date, Double temperature, Double humidity, 
                   Double pressure, String weatherCondition, Double heatIndex) {
        this.date = date;
        this.temperature = temperature;
        this.humidity = humidity;
        this.pressure = pressure;
        this.weatherCondition = weatherCondition;
        this.heatIndex = heatIndex;
        if (date != null) {
            this.month = date.getMonthValue();
            this.year = date.getYear();
        }
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public LocalDate getDate() {
        return date;
    }
    
    public void setDate(LocalDate date) {
        this.date = date;
        if (date != null) {
            this.month = date.getMonthValue();
            this.year = date.getYear();
        }
    }
    
    public Double getTemperature() {
        return temperature;
    }
    
    public void setTemperature(Double temperature) {
        this.temperature = temperature;
    }
    
    public Double getHumidity() {
        return humidity;
    }
    
    public void setHumidity(Double humidity) {
        this.humidity = humidity;
    }
    
    public Double getPressure() {
        return pressure;
    }
    
    public void setPressure(Double pressure) {
        this.pressure = pressure;
    }
    
    public String getWeatherCondition() {
        return weatherCondition;
    }
    
    public void setWeatherCondition(String weatherCondition) {
        this.weatherCondition = weatherCondition;
    }
    
    public Double getHeatIndex() {
        return heatIndex;
    }
    
    public void setHeatIndex(Double heatIndex) {
        this.heatIndex = heatIndex;
    }
    
    public Integer getMonth() {
        return month;
    }
    
    public void setMonth(Integer month) {
        this.month = month;
    }
    
    public Integer getYear() {
        return year;
    }
    
    public void setYear(Integer year) {
        this.year = year;
    }
}
