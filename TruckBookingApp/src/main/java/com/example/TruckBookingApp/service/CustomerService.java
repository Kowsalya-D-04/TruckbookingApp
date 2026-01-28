package com.example.TruckBookingApp.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.example.TruckBookingApp.model.Customer;
import com.example.TruckBookingApp.model.LoadRequest;
import com.example.TruckBookingApp.model.Payment;
import com.example.TruckBookingApp.model.Trip;
import com.example.TruckBookingApp.repository.CustomerRepository;
import com.example.TruckBookingApp.repository.LoadRequestRepository;
import com.example.TruckBookingApp.repository.PaymentRepository;
import com.example.TruckBookingApp.repository.TripRepository;

import java.time.LocalDateTime;
import java.util.*;

@Service
@Transactional
public class CustomerService {
    
    @Autowired private CustomerRepository customerRepository;
    @Autowired private LoadRequestRepository loadRequestRepository;
    @Autowired private TripRepository tripRepository;
    @Autowired private PaymentRepository paymentRepository;
    
    // Customer Registration
//    public Map<String, Object> registerCustomer(Map<String, Object> customerData) {
//        Map<String, Object> response = new HashMap<>();
//        
//        try {
//            String phone = (String) customerData.get("phoneNumber");
//            String email = (String) customerData.get("email");
//            
//            if (customerRepository.existsByPhoneNumber(phone)) {
//                return errorResponse("Phone number already registered");
//            }
//            if (customerRepository.existsByEmail(email)) {
//                return errorResponse("Email already registered");
//            }
//            
//            Customer customer = new Customer();
//            customer.setName((String) customerData.get("name"));
//            customer.setPhoneNumber(phone);
//            customer.setPassword((String) customerData.get("password"));
//            customer.setEmail(email);
//            customer.setAddress((String) customerData.get("address"));
//            
//            Customer savedCustomer = customerRepository.save(customer);
//            
//            response.put("success", true);
//            response.put("message", "Registration successful");
//            response.put("customerId", savedCustomer.getId());
//            response.put("name", savedCustomer.getName());
//            
//        } catch (Exception e) {
//            response.put("success", false);
//            response.put("message", "Registration failed: " + e.getMessage());
//        }
//        
//        return response;
//    }
    public Map<String, Object> registerCustomer(Map<String, Object> customerData) {
        Map<String, Object> response = new HashMap<>();

        try {
            String phone = (String) customerData.get("phoneNumber");
            String email = (String) customerData.get("email");

            if (customerRepository.existsByPhoneNumber(phone)) {
                return errorResponse("Phone number already registered");
            }
            if (customerRepository.existsByEmail(email)) {
                return errorResponse("Email already registered");
            }

            Customer customer = new Customer();
            customer.setName((String) customerData.get("name"));
            customer.setPhoneNumber(phone);
            customer.setPassword((String) customerData.get("password"));
            customer.setEmail(email);
            customer.setAddress((String) customerData.get("address"));

            Customer savedCustomer = customerRepository.save(customer);

            response.put("success", true);
            response.put("message", "Registration successful");
            response.put("customerId", savedCustomer.getId());
            response.put("name", savedCustomer.getName());

        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "Registration failed: " + e.getMessage());
        }

        return response;
    }

    
    // Customer Login
    public Map<String, Object> loginCustomer(String phoneNumber, String password) {
        Map<String, Object> response = new HashMap<>();
        
        Customer customer = customerRepository.findByPhoneNumberAndPassword(phoneNumber, password)
                .orElse(null);
        
        if (customer != null) {
            response.put("success", true);
            response.put("message", "Login successful");
            response.put("customerId", customer.getId());
            response.put("name", customer.getName());
            response.put("email", customer.getEmail());
        } else {
            response.put("success", false);
            response.put("message", "Invalid phone number or password");
        }
        
        return response;
    }
    
    // Create Load Request
    public Map<String, Object> createLoadRequest(Long customerId, Map<String, Object> loadRequestData) {
        Map<String, Object> response = new HashMap<>();
        
        try {
            Customer customer = customerRepository.findById(customerId).orElse(null);
            if (customer == null) {
                return errorResponse("Customer not found");
            }
            
            LoadRequest loadRequest = new LoadRequest();
            loadRequest.setPickupLocation((String) loadRequestData.get("pickupLocation"));
            loadRequest.setDropLocation((String) loadRequestData.get("dropLocation"));
            loadRequest.setLoadType((String) loadRequestData.get("loadType"));
            loadRequest.setWeight(Double.valueOf(loadRequestData.get("weight").toString()));
            loadRequest.setCustomer(customer);
            
            if (loadRequestData.containsKey("preferredTruckType")) {
                loadRequest.setPreferredTruckType((String) loadRequestData.get("preferredTruckType"));
            }
            if (loadRequestData.containsKey("goodsDescription")) {
                loadRequest.setGoodsDescription((String) loadRequestData.get("goodsDescription"));
            }
            
            LoadRequest savedRequest = loadRequestRepository.save(loadRequest);
            
            response.put("success", true);
            response.put("message", "Load request submitted");
            response.put("requestId", savedRequest.getRequestId());
            response.put("loadRequestId", savedRequest.getId());
            response.put("status", "PENDING");
            
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "Failed to create load request: " + e.getMessage());
        }
        
        return response;
    }
    
    // Get Customer Load Requests
    public List<LoadRequest> getCustomerLoadRequests(Long customerId) {
        return loadRequestRepository.findByCustomerId(customerId);
    }
    //get Trip
    public Map<String, Object> getTripByLoadRequest(String loadRequestId) {

        Map<String, Object> response = new HashMap<>();

        Trip trip = tripRepository
                .findByLoadRequestLoadRequestId(loadRequestId)
                .orElse(null);

        if (trip == null) {
            response.put("success", false);
            response.put("message", "No trip assigned yet");
            return response;
        }

        response.put("success", true);
        response.put("tripEntityId", trip.getId());
        response.put("tripId", trip.getTripId());
        response.put("tripStatus", trip.getTripStatus());

        // ⭐ FIX IS HERE
        if (trip.getDriver() != null) {
            response.put("driverId", trip.getDriver().getId());
            response.put("driverName", trip.getDriver().getFullName());
        } else {
            response.put("driverId", null);
            response.put("driverName", null);
        }

        return response;
    }

    
    // Make Payment
    public Map<String, Object> createPayment(Long tripId, Map<String, Object> paymentData) {
        Map<String, Object> response = new HashMap<>(); // ALWAYS initialize

        try {
            // Check trip exists
            Trip trip = tripRepository.findById(tripId).orElse(null);
            if (trip == null) {
                response.put("success", false);
                response.put("message", "Trip not found");
                return response; // NEVER return null
            }

            // Validate required fields
            if (!paymentData.containsKey("amount") || !paymentData.containsKey("paymentMode")) {
                response.put("success", false);
                response.put("message", "Amount and payment mode are required");
                return response;
            }

            // Create Payment
            Payment payment = new Payment();
            payment.setAmount(Double.valueOf(paymentData.get("amount").toString()));
            payment.setPaymentMode((String) paymentData.get("paymentMode"));
            payment.setPaymentStatus(paymentData.getOrDefault("paymentStatus", "PENDING").toString());
            payment.setTrip(trip); // MUST link trip

            if (paymentData.containsKey("transactionId")) {
                payment.setTransactionId((String) paymentData.get("transactionId"));
            }
            if (paymentData.containsKey("upiId")) {
                payment.setUpiId((String) paymentData.get("upiId"));
            }

            // Save payment
            Payment savedPayment = paymentRepository.save(payment);

            // Update trip
            trip.setTripStatus("COMPLETED");
            trip.setEndTime(LocalDateTime.now());
            tripRepository.save(trip);

            // Success response
            response.put("success", true);
            response.put("message", "Payment successful");
            response.put("paymentId", savedPayment.getPaymentId());
            response.put("amount", savedPayment.getAmount());

        } catch (Exception e) {
            e.printStackTrace(); // Log exact reason
            response.put("success", false);
            response.put("message", "Payment failed: " + e.getMessage());
        }

        return response; // NEVER null
    }

	private Map<String, Object> errorResponse(String string) {
		// TODO Auto-generated method stub
		return null;
	}

	public Map<String, Object> getTripByLoadRequest1(String loadRequestId) {
		// TODO Auto-generated method stub
		return null;
	}

	public boolean processTripPayment(Long numericTripId, Payment paymentRequest) {
		// TODO Auto-generated method stub
		return false;
	}


	public Customer register(Customer customer) {
		// TODO Auto-generated method stub
		return null;
	}
}
