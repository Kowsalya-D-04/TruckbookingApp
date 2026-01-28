package com.example.TruckBookingApp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.TruckBookingApp.model.DriverLoadRequest;
import com.example.TruckBookingApp.repository.DriverLoadRequestRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class DriverLoadRequestService {

    @Autowired
    private DriverLoadRequestRepository repository;

    // ✅ CREATE LOAD REQUEST
    public DriverLoadRequest createRequest(DriverLoadRequest request) {
        request.setStatus("PENDING");
       
        return repository.save(request);
    }

    // ✅ GET ALL LOAD REQUESTS
    public List<DriverLoadRequest> getAllRequests() {
        return repository.findAll();
    }

    // ✅ GET BY DRIVER ID
    public List<DriverLoadRequest> getByDriver(Long driverId) {
        return repository.findByDriverId(driverId);
    }

    // ✅ GET BY ID
    public Optional<DriverLoadRequest> getById(Long id) {
        return repository.findById(id);
    }

    // ✅ UPDATE STATUS (Admin / Driver)
    public DriverLoadRequest updateStatus(Long id, String status) {
        DriverLoadRequest request =
                repository.findById(id)
                        .orElseThrow(() -> new RuntimeException("Request not found"));

        request.setStatus(status);
        
        return repository.save(request);
    }
}