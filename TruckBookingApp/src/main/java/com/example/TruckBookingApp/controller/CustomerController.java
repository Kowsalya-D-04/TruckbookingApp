package com.example.TruckBookingApp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.TruckBookingApp.model.Customer;
import com.example.TruckBookingApp.model.LoadRequest;
import com.example.TruckBookingApp.model.Payment;
import com.example.TruckBookingApp.model.Trip;
import com.example.TruckBookingApp.repository.CustomerRepository;
import com.example.TruckBookingApp.repository.PaymentRepository;
import com.example.TruckBookingApp.repository.TripRepository;
import com.example.TruckBookingApp.service.CustomerService;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/customer")
@CrossOrigin(origins = "*")
public class CustomerController {
    
    @Autowired
    private CustomerService customerService;
    @Autowired
    private TripRepository tripRepository;

    @Autowired
    private PaymentRepository paymentRepository;
    @Autowired
    private CustomerRepository customerRepository;

//    @PostMapping("/register")
//    public ResponseEntity<Map<String, Object>> registerCustomer(@RequestBody Map<String, Object> customerData) {
//        Map<String, Object> response = customerService.registerCustomer(customerData);
//        return getResponseEntity(response);
//    }
//    
//    private ResponseEntity<Map<String, Object>> getResponseEntity(Map<String, Object> response) {
//		// TODO Auto-generated method stub
//		return null;
//	}
//
//	@PostMapping("/login")
//    public ResponseEntity<Map<String, Object>> loginCustomer(@RequestBody Map<String, String> credentials) {
//        String phone = credentials.get("phoneNumber");
//        String password = credentials.get("password");
//        Map<String, Object> response = customerService.loginCustomer(phone, password);
//        return getResponseEntity(response);
//    }
//    
//    @PostMapping("/{customerId}/load-request")
//    public ResponseEntity<Map<String, Object>> createLoadRequest(
//            @PathVariable Long customerId,
//            @RequestBody Map<String, Object> loadRequestData) {
//        Map<String, Object> response = customerService.createLoadRequest(customerId, loadRequestData);
//        return getResponseEntity(response);
//    }
//    
//    @GetMapping("/{customerId}/load-requests")
//    public ResponseEntity<List<LoadRequest>> getLoadRequests(@PathVariable Long customerId) {
//        List<LoadRequest> requests = customerService.getCustomerLoadRequests(customerId);
//        return ResponseEntity.ok(requests);
//    }
//    
//    @GetMapping("/load-request/{loadRequestId}/trip")
//    public ResponseEntity<Map<String, Object>> getTripDetails(@PathVariable String loadRequestId) {
//        Map<String, Object> response = customerService.getTripByLoadRequest(loadRequestId);
//        return ResponseEntity.ok(response);
//    }
// 
//
//    
//    @PostMapping("/trip/{tripId}/payment")
//    public ResponseEntity<?> makePayment(@PathVariable String tripId,
//                                         @RequestBody Map<String, Object> paymentRequest) {
//        try {
//            if (!tripId.matches("TRIP-\\d+")) {
//                return ResponseEntity.badRequest()
//                        .body(Map.of("success", false, "message", "Invalid trip ID format"));
//            }
//
//            Long numericTripId = Long.parseLong(tripId.substring(5));
//            Map<String, Object> response = customerService.createPayment(numericTripId, paymentRequest);
//
//            if (response == null) {
//                response = new HashMap<>();
//                response.put("success", false);
//                response.put("message", "Server error: response is null");
//            }
//
//            Boolean success = Boolean.TRUE.equals(response.get("success"));
//            if (success) {
//                return ResponseEntity.ok(response);
//            } else {
//                return ResponseEntity.status(422).body(response);
//            }
//
//        } catch (NumberFormatException e) {
//            return ResponseEntity.badRequest()
//                    .body(Map.of("success", false, "message", "Invalid numeric trip ID"));
//        } catch (Exception e) {
//            e.printStackTrace();
//            return ResponseEntity.status(500)
//                    .body(Map.of("success", false, "message", "Server error: " + e.getMessage()));
//        }
//    }
//}
    
   
 // ================= REGISTER =================
//        @PostMapping("/register")
//        public ResponseEntity<Map<String, Object>> registerCustomer(
//                @RequestBody Map<String, Object> customerData) {
//
//            Map<String, Object> response = customerService.registerCustomer(customerData);
//            return getResponseEntity(response);
//        }
//    @PostMapping("/register")
//    public ResponseEntity<?> registerCustomer(@RequestBody Customer customer) {
//        // 1️⃣ Check if request body is null
//        if (customer == null) {
//            return ResponseEntity
//                    .badRequest()
//                    .body(Map.of("message", "Customer data is missing"));
//        }
//
//        try {
//            // 2️⃣ Save the customer
//            Customer savedCustomer = customerRepository.save(customer);
//
//            // 3️⃣ Check if save returned null (very rare, but safe to check)
//            if (savedCustomer == null) {
//                return ResponseEntity
//                        .status(HttpStatus.INTERNAL_SERVER_ERROR)
//                        .body(Map.of("message", "Failed to save customer"));
//            }
//
//            // 4️⃣ Return success with saved customer ID
//            return ResponseEntity.ok(Map.of(
//                    "message", "Customer registered successfully",
//                    "customerId", savedCustomer.getId()
//            ));
//
//        } catch (Exception e) {
//        	e.printStackTrace();
//            // 5️⃣ Catch database errors or other exceptions
//            return ResponseEntity
//                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
//                    .body(Map.of(
//                            "message", "Error while registering customer",
//                            "error", e.getMessage()
//                    ));
//        }
//    }
    @PostMapping("/register")
    public ResponseEntity<?> registerCustomer(@RequestBody Customer customer) {

        if (customer.getPhoneNumber() == null) {
            return ResponseEntity.badRequest()
                    .body(Map.of("message", "Phone number is required"));
        }

        Customer savedCustomer = customerRepository.save(customer);

        return ResponseEntity.ok(Map.of(
                "success", true,
                "message", "Customer registered successfully",
                "customerId", savedCustomer.getId()
        ));
    }
    
        // ================= LOGIN =================
        @PostMapping("/login")
        public ResponseEntity<Map<String, Object>> loginCustomer(
                @RequestBody Map<String, String> credentials) {

            String phone = credentials.get("phoneNumber");
            String password = credentials.get("password");

            Map<String, Object> response = customerService.loginCustomer(phone, password);
            return getResponseEntity(response);
        }

        // ================= CREATE LOAD REQUEST =================
        @PostMapping("/{customerId}/load-request")
        public ResponseEntity<Map<String, Object>> createLoadRequest(
                @PathVariable Long customerId,
                @RequestBody Map<String, Object> loadRequestData) {

            Map<String, Object> response =
                    customerService.createLoadRequest(customerId, loadRequestData);
            return getResponseEntity(response);
        }

        // ================= GET LOAD REQUESTS =================
        @GetMapping("/{customerId}/load-requests")
        public ResponseEntity<List<LoadRequest>> getLoadRequests(
                @PathVariable Long customerId) {

            List<LoadRequest> requests =
                    customerService.getCustomerLoadRequests(customerId);
            return ResponseEntity.ok(requests);
        }

        // ================= GET TRIP DETAILS =================
        @GetMapping("/load-request/{loadRequestId}/trip")
        public ResponseEntity<Map<String, Object>> getTripDetails(
                @PathVariable String loadRequestId) {

            Map<String, Object> response =
                    customerService.getTripByLoadRequest(loadRequestId);
            return getResponseEntity(response);
        }
        @PutMapping("/admin/customers/{id}")
        public Customer updateCustomer(@PathVariable Long id,
                                       @RequestBody Customer customer) {
            customer.setId(id);
            return customerRepository.save(customer);
        }

        @DeleteMapping("/admin/customers/{id}")
        public void deleteCustomer(@PathVariable Long id) {
            customerRepository.deleteById(id);
        }


        // ================= MAKE PAYMENT =================
        // ===== Make Payment for a Trip =====
        @PostMapping("/trip/{tripId}/payment")
        public ResponseEntity<?> makePayment(@PathVariable String tripId,
                                             @RequestBody Map<String, Object> paymentRequest) {

            // Validate tripId format
            if (!tripId.startsWith("TRIP-")) {
                return ResponseEntity.badRequest()
                        .body(Map.of("success", false, "message", "Invalid trip ID format"));
            }

            // Extract numeric ID from TRIP- prefix
            Long numericTripId;
            try {
                numericTripId = Long.parseLong(tripId.replace("TRIP-", ""));
            } catch (NumberFormatException e) {
                return ResponseEntity.badRequest()
                        .body(Map.of("success", false, "message", "Trip ID must be numeric after TRIP-"));
            }

            // Fetch trip from database
            Optional<Trip> tripOptional = tripRepository.findById(numericTripId);
            if (tripOptional.isEmpty()) {
                return ResponseEntity.status(404)
                        .body(Map.of("success", false, "message", "Trip not found"));
            }

            Trip trip = tripOptional.get();

            // Extract payment info
            Double amount;
            String paymentMode;
            try {
                amount = Double.parseDouble(paymentRequest.get("amount").toString());
                paymentMode = paymentRequest.get("paymentMode").toString();
            } catch (Exception e) {
                return ResponseEntity.badRequest()
                        .body(Map.of("success", false, "message", "Invalid payment data"));
            }

            // Create payment object
            Payment payment = new Payment();
            payment.setAmount(amount);
            payment.setPaymentMode(paymentMode);
            payment.setPaymentId("PAY-" + System.currentTimeMillis()); // simple unique ID
            paymentRepository.save(payment);

            // Mark trip as paid (optional)
            trip.setPayment(payment);
            tripRepository.save(trip);

            return ResponseEntity.ok(Map.of(
                    "success", true,
                    "message", "Payment successful",
                    "tripId", tripId,
                    "paymentId", payment.getPaymentId()
            ));
        }
    


        // ================= COMMON RESPONSE HANDLER =================
        private ResponseEntity<Map<String, Object>> getResponseEntity(
                Map<String, Object> response) {

            if (response == null) {
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                        .body(Map.of(
                                "success", false,
                                "message", "Server error: response is null"
                        ));
            }

            Boolean success = Boolean.TRUE.equals(response.get("success"));

            if (success) {
                return ResponseEntity.ok(response);
            } else {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                        .body(response);
            }
        }
    }
