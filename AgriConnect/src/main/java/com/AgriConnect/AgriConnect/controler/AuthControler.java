package com.AgriConnect.AgriConnect.controler; // Corrected Package

import com.AgriConnect.AgriConnect.model.farmer; // Corrected Import
import com.AgriConnect.AgriConnect.repository.FarmerRepository; // Corrected Import
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.AgriConnect.AgriConnect.model.LoginRequest;// Import the new class
import com.AgriConnect.AgriConnect.model.buyer;
import com.AgriConnect.AgriConnect.repository.BuyerRepository;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class AuthControler {
    @Autowired
    private FarmerRepository farmerRepo;
    @PostMapping("/register-farmer")
    public ResponseEntity<?> registerFarmer(@RequestBody farmer farmerData) {
        // 1. Check if email already exists
        if (farmerRepo.findByEmail(farmerData.getEmail()) != null) {
            return ResponseEntity.badRequest().body("Error: Email already exists!");
        }
        // 2. Save the farmer data
        farmerRepo.save(farmerData);
        return ResponseEntity.ok("Registration Successful!");
    }

        // ... inside the class, below the register method ...

        @PostMapping("/login-farmer")
        public ResponseEntity<?> loginFarmer(@RequestBody LoginRequest loginRequest) {
            // 1. Find farmer by email
            farmer foundFarmer = farmerRepo.findByEmail(loginRequest.getEmail());

            // 2. Check if farmer exists AND password matches
            if (foundFarmer != null && foundFarmer.getPassword().equals(loginRequest.getPassword())) {
                return ResponseEntity.ok("Login Successful");
            }

            return ResponseEntity.status(401).body("Invalid Email or Password");
        }

    @Autowired
    private BuyerRepository buyerRepo; // Add this near your farmerRepo

    // --- BUYER REGISTRATION ---
    @PostMapping("/register-buyer")
    public ResponseEntity<?> registerBuyer(@RequestBody buyer buyerData) {
        if (buyerRepo.findByEmail(buyerData.getEmail()) != null) {
            return ResponseEntity.badRequest().body("Error: Email already exists!");
        }
        buyerRepo.save(buyerData);
        return ResponseEntity.ok("Buyer Registration Successful!");
    }

    // --- BUYER LOGIN ---
    @PostMapping("/login-buyer")
    public ResponseEntity<?> loginBuyer(@RequestBody LoginRequest loginRequest) {
        buyer foundBuyer = buyerRepo.findByEmail(loginRequest.getEmail());

        if (foundBuyer != null && foundBuyer.getPassword().equals(loginRequest.getPassword())) {
            return ResponseEntity.ok("Login Successful");
        }
        return ResponseEntity.status(401).body("Invalid Email or Password");
    }
}