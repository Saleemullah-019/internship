package com.example.demo.service;

import com.example.demo.model.Climate;
import com.example.demo.repository.ClimateRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ClimateService {
    
    @Autowired
    private ClimateRepository climateRepository;
    
    public List<Climate> getAllClimate() {
        return climateRepository.findAll();
    }
    
    public Optional<Climate> getClimateById(Long id) {
        return climateRepository.findById(id);
    }
    
    public Climate saveClimate(Climate climate) {
        return climateRepository.save(climate);
    }
    
    public void deleteClimate(Long id) {
        climateRepository.deleteById(id);
    }
    
    public List<Climate> getClimateByLocation(String location) {
        return climateRepository.findByLocation(location);
    }
    
    public Climate updateClimate(Long id, Climate climateDetails) {
        Optional<Climate> climate = climateRepository.findById(id);
        if (climate.isPresent()) {
            Climate existingClimate = climate.get();
            if (climateDetails.getTemperature() != null) {
                existingClimate.setTemperature(climateDetails.getTemperature());
            }
            if (climateDetails.getHumidity() != null) {
                existingClimate.setHumidity(climateDetails.getHumidity());
            }
            if (climateDetails.getPressure() != null) {
                existingClimate.setPressure(climateDetails.getPressure());
            }
            if (climateDetails.getLocation() != null) {
                existingClimate.setLocation(climateDetails.getLocation());
            }
            return climateRepository.save(existingClimate);
        }
        return null;
    }
}
