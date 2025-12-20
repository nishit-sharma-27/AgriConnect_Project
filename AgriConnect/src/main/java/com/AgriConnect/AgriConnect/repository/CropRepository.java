package com.AgriConnect.AgriConnect.repository;

import com.AgriConnect.AgriConnect.model.CropListing;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CropRepository extends JpaRepository<CropListing, Long> {
    // This will help us search later
    List<CropListing> findByStateAndDistrict(String state, String district);
}