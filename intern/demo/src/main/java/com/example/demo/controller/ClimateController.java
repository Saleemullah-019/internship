package com.example.demo.controller;

import com.example.demo.model.Climate;
import com.example.demo.service.ClimateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/climate")
@CrossOrigin(origins = "*")
public class ClimateController {
    
    @Autowired
    private ClimateService climateService;
    
    @GetMapping
    public ResponseEntity<List<Climate>> getAllClimate() {
        List<Climate> climates = climateService.getAllClimate();
        return new ResponseEntity<>(climates, HttpStatus.OK);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Climate> getClimateById(@PathVariable Long id) {
        Optional<Climate> climate = climateService.getClimateById(id);
        return climate.map(value -> new ResponseEntity<>(value, HttpStatus.OK))
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
    
    @GetMapping("/location/{location}")
    public ResponseEntity<List<Climate>> getClimateByLocation(@PathVariable String location) {
        List<Climate> climates = climateService.getClimateByLocation(location);
        return new ResponseEntity<>(climates, HttpStatus.OK);
    }
    
    @PostMapping
    public ResponseEntity<Climate> createClimate(@RequestBody Climate climate) {
        Climate savedClimate = climateService.saveClimate(climate);
        return new ResponseEntity<>(savedClimate, HttpStatus.CREATED);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Climate> updateClimate(@PathVariable Long id, @RequestBody Climate climate) {
        Climate updatedClimate = climateService.updateClimate(id, climate);
        if (updatedClimate != null) {
            return new ResponseEntity<>(updatedClimate, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteClimate(@PathVariable Long id) {
        climateService.deleteClimate(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
