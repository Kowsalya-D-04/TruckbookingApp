package com.example.TruckBookingApp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.TruckBookingApp.model.DriverLoadRequest;
import java.util.List;

public interface DriverLoadRequestRepository
        extends JpaRepository<DriverLoadRequest, Long> {

    // 🔹 Driver wise load requests
    List<DriverLoadRequest> findByDriverId(Long driverId);

    // 🔹 Status wise (optional – admin use)
    List<DriverLoadRequest> findByStatus(String status);
}
