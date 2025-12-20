package com.AgriConnect.AgriConnect.controler;

import com.AgriConnect.AgriConnect.model.CropListing;
import com.AgriConnect.AgriConnect.repository.CropRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class CropController {

    // Folder where images will be saved
    public static String UPLOAD_DIRECTORY = System.getProperty("user.dir") + "/uploads";

    @Autowired
    private CropRepository cropRepo;



    // --- NEW SEARCH ENDPOINT ---
    @GetMapping("/search-crops")
    public ResponseEntity<java.util.List<CropListing>> searchCrops(
            @RequestParam(required = false) String state,
            @RequestParam(required = false) String district) {

        java.util.List<CropListing> crops;

        if (state != null && district != null && !state.isEmpty() && !district.isEmpty()) {
            // If user selected State & District, filter by them
            crops = cropRepo.findByStateAndDistrict(state, district);
        } else {
            // Otherwise, return ALL crops
            crops = cropRepo.findAll();
        }

        return ResponseEntity.ok(crops);
    }
    @PostMapping("/upload-crop")
    public ResponseEntity<?> uploadCrop(
            @RequestParam("state") String state,
            @RequestParam("district") String district,
            @RequestParam("cropName") String cropName,
            @RequestParam("cropType") String cropType,
            @RequestParam("quantity") double quantity,
            @RequestParam("price") double price,
            @RequestParam("description") String description,
            @RequestParam("cropImage") MultipartFile file) throws IOException {

        // 1. Save the Image File
        Path fileNameAndPath = Paths.get(UPLOAD_DIRECTORY, file.getOriginalFilename());

        // Create folder if it doesn't exist
        if (!Files.exists(Paths.get(UPLOAD_DIRECTORY))) {
            Files.createDirectories(Paths.get(UPLOAD_DIRECTORY));
        }

        Files.write(fileNameAndPath, file.getBytes());

        // 2. Save Data to Database
        CropListing crop = new CropListing();
        crop.setState(state);
        crop.setDistrict(district);
        crop.setCropName(cropName);
        crop.setCropType(cropType);
        crop.setQuantity(quantity);
        crop.setPrice(price);
        crop.setDescription(description);
        crop.setImageFileName(file.getOriginalFilename());

        cropRepo.save(crop);

        return ResponseEntity.ok("Crop Uploaded Successfully!");
    }
}