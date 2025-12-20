package com.AgriConnect.AgriConnect.repository;

import com.AgriConnect.AgriConnect.model.farmer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FarmerRepository extends JpaRepository<farmer, Long> {
    // This allows us to find a farmer by email to check for duplicates
    farmer findByEmail(String email);
}