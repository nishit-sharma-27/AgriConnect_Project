package com.AgriConnect.AgriConnect.repository;

import com.AgriConnect.AgriConnect.model.buyer;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BuyerRepository extends JpaRepository<buyer, Long> {
    buyer findByEmail(String email);

    // This will help us search for buyers by name later!
    List<buyer> findByFullNameContainingIgnoreCase(String name);
}