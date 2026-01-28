package com.example.TruckBookingApp.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Entity
@Table(name = "driver_load_requests")
public class DriverLoadRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // ================= BASIC DETAILS =================

    @Column(name = "driver_id")
    private Long driverId;

    @Column(name = "driver_name")
    private String driverName;

    private String name;

    @Column(name = "phone_number")
    private String phoneNumber;

    // ================= VEHICLE DETAILS =================

    @Column(name = "vehicle_number")
    private String vehicleNumber;

    @Column(name = "vehicle_capacity")
    private String vehicleCapacity;

    @Column(name = "vehicle_type")
    private String vehicleType;

    // ================= AVAILABILITY =================

    @Column(name = "available_from_date")
    private LocalDate availableFromDate;

    @Column(name = "available_from_time")
    private LocalTime availableFromTime;

    @Column(name = "available_to_time")
    private LocalTime availableToTime;

    // ================= LOAD DETAILS =================

    @Column(name = "pickup_location")
    private String pickupLocation;

    @Column(name = "drop_location")
    private String dropLocation;

    @Column(name = "current_location")
    private String currentLocation;

    @Column(name = "destination_location")
    private String destinationLocation;

    @Column(name = "load_type")
    private String loadType;

    private Double weight;

    @Column(name = "need_load")
    private String needLoad;

    private String message;

    // ================= BIDDING / TRIP =================

    @Column(name = "bid_amount")
    private Double bidAmount;

    @Column(name = "trip_id")
    private Long tripId;

    @Column(name = "proposed_delivery_time")
    private LocalDateTime proposedDeliveryTime;

    // ================= STATUS & AUDIT =================

    private String status;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
     
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    // ================= AUTO TIMESTAMPS =================

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.status = "PENDING";
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }

    // ================= GETTERS & SETTERS =================

    public Long getId() { return id; }

    public Long getDriverId() { return driverId; }
    public void setDriverId(Long driverId) { this.driverId = driverId; }

    public String getDriverName() { return driverName; }
    public void setDriverName(String driverName) { this.driverName = driverName; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }

    public String getVehicleNumber() { return vehicleNumber; }
    public void setVehicleNumber(String vehicleNumber) { this.vehicleNumber = vehicleNumber; }

    public String getVehicleCapacity() { return vehicleCapacity; }
    public void setVehicleCapacity(String vehicleCapacity) { this.vehicleCapacity = vehicleCapacity; }

    public String getVehicleType() { return vehicleType; }
    public void setVehicleType(String vehicleType) { this.vehicleType = vehicleType; }

    public LocalDate getAvailableFromDate() { return availableFromDate; }
    public void setAvailableFromDate(LocalDate availableFromDate) { this.availableFromDate = availableFromDate; }

    public LocalTime getAvailableFromTime() { return availableFromTime; }
    public void setAvailableFromTime(LocalTime availableFromTime) { this.availableFromTime = availableFromTime; }

    public LocalTime getAvailableToTime() { return availableToTime; }
    public void setAvailableToTime(LocalTime availableToTime) { this.availableToTime = availableToTime; }

    public String getPickupLocation() { return pickupLocation; }
    public void setPickupLocation(String pickupLocation) { this.pickupLocation = pickupLocation; }

    public String getDropLocation() { return dropLocation; }
    public void setDropLocation(String dropLocation) { this.dropLocation = dropLocation; }

    public String getCurrentLocation() { return currentLocation; }
    public void setCurrentLocation(String currentLocation) { this.currentLocation = currentLocation; }

    public String getDestinationLocation() { return destinationLocation; }
    public void setDestinationLocation(String destinationLocation) { this.destinationLocation = destinationLocation; }

    public String getLoadType() { return loadType; }
    public void setLoadType(String loadType) { this.loadType = loadType; }

    public Double getWeight() { return weight; }
    public void setWeight(Double weight) { this.weight = weight; }

    public String getNeedLoad() { return needLoad; }
    public void setNeedLoad(String needLoad) { this.needLoad = needLoad; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public Double getBidAmount() { return bidAmount; }
    public void setBidAmount(Double bidAmount) { this.bidAmount = bidAmount; }

    public Long getTripId() { return tripId; }
    public void setTripId(Long tripId) { this.tripId = tripId; }

    public LocalDateTime getProposedDeliveryTime() { return proposedDeliveryTime; }
    public void setProposedDeliveryTime(LocalDateTime proposedDeliveryTime) {
        this.proposedDeliveryTime = proposedDeliveryTime;
    }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
}