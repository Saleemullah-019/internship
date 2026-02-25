package com.example.demo.repository;

import com.example.demo.model.Climate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ClimateRepository extends JpaRepository<Climate, Long> {
    
    List<Climate> findByLocation(String location);
    
}
