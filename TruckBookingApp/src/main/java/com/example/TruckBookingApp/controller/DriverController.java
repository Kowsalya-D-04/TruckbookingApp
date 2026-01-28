package com.example.TruckBookingApp.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.core.io.UrlResource;
import com.example.TruckBookingApp.model.Driver;
import com.example.TruckBookingApp.model.DriverLoadRequest;
import com.example.TruckBookingApp.model.Trip;
import com.example.TruckBookingApp.repository.DriverRepository;
import com.example.TruckBookingApp.service.DriverLoadRequestService;
import com.example.TruckBookingApp.service.DriverService;

import jakarta.annotation.Resource;
import java.nio.file.Path;
import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
@RestController
@RequestMapping("/api/driver")
@CrossOrigin(origins = "*")
public class DriverController {
    
    @Autowired
    private DriverService driverService;
    @Autowired
    private DriverRepository driverRepository;
    @Autowired
    private DriverLoadRequestService driverLoadRequestService;


         // ================== CONFIG ==================
        private final String uploadDir = "C:/TruckAppUploads/";
        private final String fileBaseUrl = "http://localhost:8080/files/";
		private DriverLoadRequestService loadRequestService;

        // ================== SAVE FILE (ONLY FILENAME) ==================
        private String saveFile(MultipartFile file) throws IOException {
            if (file == null || file.isEmpty()) return null;

            File dir = new File(uploadDir);
            if (!dir.exists()) dir.mkdirs();

            String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();
            File destination = new File(dir, fileName);
            file.transferTo(destination);

            return fileName; // ✅ only filename
        }

        // ================== BUILD FILE URL ==================
        private String buildFileUrl(String filePath, String defaultFile) {
            if (filePath == null || filePath.isBlank()) {
                return fileBaseUrl + defaultFile;
            }

            String fileName = filePath;

            // handle old absolute paths
            if (fileName.contains("/") || fileName.contains("\\")) {
                fileName = fileName.substring(fileName.lastIndexOf("/") + 1);
            }

            return fileBaseUrl + fileName;
        }

        // ================== REGISTER DRIVER ==================
        @PostMapping("/register")
        public ResponseEntity<Map<String, Object>> registerDriver(
                @RequestParam String fullName,
                @RequestParam String phoneNumber,
                @RequestParam String email,
                @RequestParam String password,
                @RequestParam String licenseNumber,
                @RequestParam String rcNumber,
                @RequestParam String insuranceNumber,
                @RequestParam String truckNumber,
                @RequestParam String truckType,
                @RequestParam String truckMake,
                @RequestParam String truckModel,
                @RequestParam String truckColor,
                @RequestParam String truckYear,
                @RequestParam String truckCapacity,
                @RequestParam String fuelType,
                @RequestParam String address,
                @RequestParam(required = false) MultipartFile driverPhoto,
                @RequestParam(required = false) MultipartFile licenseImage,
                @RequestParam(required = false) MultipartFile rcBook,
                @RequestParam(required = false) MultipartFile insuranceFile,
                @RequestParam(required = false) MultipartFile truckImage
        ) throws IOException {

            Map<String, Object> response = new HashMap<>();

            // ================== DUPLICATE CHECKS ==================
            if (driverRepository.existsByLicenseNumber(licenseNumber)) {
                response.put("success", false);
                response.put("message", "License number already exists");
                return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
            }

            if (driverRepository.existsByPhoneNumber(phoneNumber)) {
                response.put("success", false);
                response.put("message", "Phone number already exists");
                return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
            }

            if (driverRepository.existsByEmail(email)) {
                response.put("success", false);
                response.put("message", "Email already exists");
                return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
            }

            if (driverRepository.existsByTruckNumber(truckNumber)) {
                response.put("success", false);
                response.put("message", "Truck number already exists");
                return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
            }

            // ================== SAVE FILES ==================
            String driverPhotoPath = saveFile(driverPhoto);
            String licenseImagePath = saveFile(licenseImage);
            String rcBookPath = saveFile(rcBook);
            String insurancePath = saveFile(insuranceFile);
            String truckImagePath = saveFile(truckImage);

            // ================== CREATE DRIVER ENTITY ==================
            Driver driver = new Driver();
            driver.setFullName(fullName);
            driver.setPhoneNumber(phoneNumber);
            driver.setEmail(email);
            driver.setPassword(password);
            driver.setLicenseNumber(licenseNumber);
            driver.setRcNumber(rcNumber);
            driver.setInsuranceNumber(insuranceNumber);
            driver.setTruckNumber(truckNumber);
            driver.setTruckType(truckType);
            driver.setTruckMake(truckMake);
            driver.setTruckModel(truckModel);
            driver.setTruckColor(truckColor);
            driver.setTruckYear(truckYear);
            driver.setTruckCapacity(truckCapacity);
            driver.setFuelType(fuelType);
            driver.setAddress(address);

            driver.setDriverPhotoPath(driverPhotoPath);
            driver.setLicenseImagePath(licenseImagePath);
            driver.setRcBookPath(rcBookPath);
            driver.setInsurancePath(insurancePath);
            driver.setTruckImagePath(truckImagePath);

            driver.setStatus("PENDING");
            driver.setRegisteredAt(LocalDateTime.now());
            driver.setRating(0.0);
            driver.setTotalTrips(0);
            driver.setCompletedTrips(0);
            driver.setTotalEarnings(0.0);

            driverRepository.save(driver);

            // ================== RESPONSE ==================
            Map<String, Object> driverData = new HashMap<>();
            driverData.put("id", driver.getId());
            driverData.put("fullName", driver.getFullName());
            driverData.put("phoneNumber", driver.getPhoneNumber());
            driverData.put("email", driver.getEmail());
            driverData.put("address", driver.getAddress());
            driverData.put("licenseNumber", driver.getLicenseNumber());
            driverData.put("rcNumber", driver.getRcNumber());
            driverData.put("insuranceNumber", driver.getInsuranceNumber());
            driverData.put("truckNumber", driver.getTruckNumber());
            driverData.put("truckType", driver.getTruckType());
            driverData.put("truckMake", driver.getTruckMake());
            driverData.put("truckModel", driver.getTruckModel());
            driverData.put("truckColor", driver.getTruckColor());
            driverData.put("truckYear", driver.getTruckYear());
            driverData.put("truckCapacity", driver.getTruckCapacity());
            driverData.put("fuelType", driver.getFuelType());
            driverData.put("status", driver.getStatus());
            driverData.put("rating", driver.getRating());
            driverData.put("totalTrips", driver.getTotalTrips());
            driverData.put("completedTrips", driver.getCompletedTrips());
            driverData.put("totalEarnings", driver.getTotalEarnings());
            driverData.put("registeredAt", driver.getRegisteredAt());

            // ================== FILE URLS ==================
            driverData.put("driverPhotoUrl",
                    buildFileUrl(driver.getDriverPhotoPath(), "default-driver.png"));
            driverData.put("licenseImageUrl",
                    buildFileUrl(driver.getLicenseImagePath(), "default-license.png"));
            driverData.put("rcBookUrl",
                    buildFileUrl(driver.getRcBookPath(), "default-rc.png"));
            driverData.put("insuranceUrl",
                    buildFileUrl(driver.getInsurancePath(), "default-insurance.png"));
            driverData.put("truckImageUrl",
                    buildFileUrl(driver.getTruckImagePath(), "default-truck.png"));

            response.put("success", true);
            response.put("driver", driverData);

            return ResponseEntity.ok(response);
        }





//login
	@PostMapping("/login")
	public ResponseEntity<?> login(@RequestBody Map<String, String> req) {
	    try {
	        Driver driver = driverService.login(
	                req.get("phoneNumber"),
	                req.get("password")
	        );

	        return ResponseEntity.ok(Map.of(
	                "success", true,
	                "driverId", driver.getId(),
	                "status", driver.getStatus()
	        ));

	    } catch (RuntimeException e) {
	        return ResponseEntity.ok(Map.of(
	                "success", false,
	                "message", e.getMessage()
	        ));
	    }
	}




    @GetMapping("/{id}/profile")
    public ResponseEntity<?> getProfile(@PathVariable Long id) {
        Driver driver = driverService.findById(id);
        if (driver == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("success", false, "message", "Driver not found"));
        }

        Map<String, Object> response = new HashMap<>();
        response.put("driverId", driver.getId());
        response.put("fullName", driver.getFullName());
        response.put("phoneNumber", driver.getPhoneNumber());
        response.put("licenseNumber", driver.getLicenseNumber());
        response.put("status", driver.getStatus());
        response.put("approvedAt", driver.getApprovedAt());
        response.put("approvedBy", driver.getApprovedBy());

        return ResponseEntity.ok(response);
    }

    
//    @GetMapping("/{driverId}/assigned-trips")
//    public ResponseEntity<Map<String, Object>> getAssignedTrips(@PathVariable Long driverId) {
//        Map<String, Object> response = driverService.getAssignedTrips(driverId);
//        return ResponseEntity.ok(response);
//    }
    
   
   

    @GetMapping("/{driverId}/assigned-trips")
    public ResponseEntity<?> getAssignedTrips(@PathVariable Long driverId) {
        return ResponseEntity.ok(driverService.getAssignedTrips(driverId));
    }
    @DeleteMapping("/admin/drivers/{id}")
    public void deleteDriver(@PathVariable Long id) {
        driverRepository.deleteById(id);
    }
    


    @PutMapping("/trip/{tripId}/status")
    public ResponseEntity<Map<String, Object>> updateTripStatus(
            @PathVariable String tripId,  // <-- Must be String
            @RequestBody Map<String, Object> requestBody) {

        String status = (String) requestBody.get("status");
        if (status == null || status.isEmpty()) {
            return ResponseEntity.badRequest()
                    .body(Map.of("success", false, "message", "Status is required"));
        }

        Map<String, Object> response = driverService.updateTripStatus(tripId, status);
        return ResponseEntity.ok(response);
    }


    // ===== Create Prebooking =====
 // 1️⃣ Prebook a trip
 // Prebook a trip
    @PostMapping("/{id}/prebook")
    public ResponseEntity<Map<String, Object>> prebookTrip(
    @PathVariable("id") Long driverId,
    @RequestBody Map<String, Object> requestBody) {


    Map<String, Object> response = driverService.prebookTrip(driverId, requestBody);
    return ResponseEntity.ok(response);
    }


    // Get all prebooked trips
    @GetMapping("/{id}/prebooked-trips")
    public ResponseEntity<List<Trip>> getPrebookedTrips(@PathVariable("id") Long driverId) {
    List<Trip> trips = driverService.getPrebookedTrips(driverId);
    return ResponseEntity.ok(trips);
    }
    



    
    @PostMapping("/{driverId}/location")
    public ResponseEntity<Map<String, Object>> updateLocation(
            @PathVariable Long driverId,
            @RequestParam Double latitude,
            @RequestParam Double longitude,
            @RequestParam String location) {
        Map<String, Object> response = driverService.updateLocation(driverId, latitude, longitude, location);
        return getResponseEntity(response);
    }
    
    private ResponseEntity<Map<String, Object>> getResponseEntity(Map<String, Object> response) {
		// TODO Auto-generated method stub
		return null;
	}



    @GetMapping("/{driverId}/details")
    public ResponseEntity<?> getDriverDetails(@PathVariable Long driverId) {

        Driver driver = driverRepository.findById(driverId)
                .orElseThrow(() -> new RuntimeException("Driver not found"));

        Map<String, Object> driverData = new HashMap<>();

        // ================== 16 TEXT DATA ==================

        driverData.put("id", driver.getId());                         // 1
        driverData.put("fullName", driver.getFullName());             // 2
        driverData.put("phoneNumber", driver.getPhoneNumber());       // 3
        driverData.put("email", driver.getEmail());                   // 4
        driverData.put("address", driver.getAddress());               // 5

        driverData.put("licenseNumber", driver.getLicenseNumber());   // 6
        driverData.put("rcNumber", driver.getRcNumber());             // 7
        driverData.put("insuranceNumber", driver.getInsuranceNumber());// 8

        driverData.put("truckNumber", driver.getTruckNumber());       // 9
        driverData.put("truckType", driver.getTruckType());           // 10
        driverData.put("truckMake", driver.getTruckMake());           // 11
        driverData.put("truckModel", driver.getTruckModel());         // 12
        driverData.put("truckCapacity", driver.getTruckCapacity());   // 13
        driverData.put("fuelType", driver.getFuelType());             // 14

        driverData.put("status", driver.getStatus());                 // 15
        driverData.put("registeredAt", driver.getRegisteredAt());     // 16

        // ================== 5 FILE URLS ==================

        driverData.put("driverPhotoUrl",
                buildFileUrl(driver.getDriverPhotoPath(), "default-driver.png"));

        driverData.put("licenseImageUrl",
                buildFileUrl(driver.getLicenseImagePath(), "default-license.png"));

        driverData.put("rcBookUrl",
                buildFileUrl(driver.getRcBookPath(), "default-rc.png"));

        driverData.put("insuranceUrl",
                buildFileUrl(driver.getInsurancePath(), "default-insurance.png"));

        driverData.put("truckImageUrl",
                buildFileUrl(driver.getTruckImagePath(), "default-truck.png"));

        // ================== RESPONSE ==================

        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("driver", driverData);

        return ResponseEntity.ok(response);
    }
///create load request

    @Autowired
    public DriverController(DriverService driverService,
                            DriverRepository driverRepository,
                            DriverLoadRequestService loadRequestService) {
        this.driverService = driverService;
        this.driverRepository = driverRepository;
        this.loadRequestService = loadRequestService;
    }
        @Autowired
        private DriverLoadRequestService service;

       // 1️⃣ CREATE LOAD REQUEST
     // URL : POST http://localhost:8080/api/driver/load-requests
     // =====================================================
     @PostMapping("/load-requests")
     public ResponseEntity<DriverLoadRequest> createLoadRequest(
     @RequestBody DriverLoadRequest request) {


     return ResponseEntity.ok(
     loadRequestService.createRequest(request)
     );
     }


     // =====================================================
     // 2️⃣ GET ALL LOAD REQUESTS (ADMIN)
     // URL : GET http://localhost:8080/api/driver/load-requests
     // =====================================================
     @GetMapping("/load-requests")
     public ResponseEntity<List<DriverLoadRequest>> getAllLoadRequests() {


     return ResponseEntity.ok(
     loadRequestService.getAllRequests()
     );
     }
     //3️⃣ GET LOAD REQUESTS BY DRIVER ID
  // URL : GET http://localhost:8080/api/driver/load-requests/driver/{driverId}
  // Example : /driver/1
  // =====================================================
  @GetMapping("/load-requests/driver/{driverId}")
  public ResponseEntity<List<DriverLoadRequest>> getByDriverId(
  @PathVariable Long driverId) {


  return ResponseEntity.ok(
  loadRequestService.getByDriver(driverId)
  );
  }


  // =====================================================
  // 4️⃣ UPDATE STATUS (APPROVED / REJECTED)
  // URL : PUT http://localhost:8080/api/driver/load-requests/{id}/status?status=APPROVED
  // =====================================================
  @PutMapping("/load-requests/{id}/status")
  public ResponseEntity<DriverLoadRequest> updateStatus(
  @PathVariable Long id,
  @RequestParam String status) {


  return ResponseEntity.ok(
  loadRequestService.updateStatus(id, status)
  );
  }
}