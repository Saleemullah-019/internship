package com.example.demo.model;

import jakarta.persistence.*;

@Entity
@Table(name = "climate")
public class Climate {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "temperature")
    private Double temperature;
    
    @Column(name = "humidity")
    private Double humidity;
    
    @Column(name = "pressure")
    private Double pressure;
    
    @Column(name = "location")
    private String location;
    
    public Climate() {}
    
    public Climate(Double temperature, Double humidity, Double pressure, String location) {
        this.temperature = temperature;
        this.humidity = humidity;
        this.pressure = pressure;
        this.location = location;
    }
    
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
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
    
    public String getLocation() {
        return location;
    }
    
    public void setLocation(String location) {
        this.location = location;
    }
}
