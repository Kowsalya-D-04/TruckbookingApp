package com.example.TruckBookingApp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.TruckBookingApp.model.Driver;
import com.example.TruckBookingApp.model.LoadRequest;
import java.util.List;
import java.util.Optional;

//@Repository
//public interface LoadRequestRepository extends JpaRepository<LoadRequest, String> {
//    List<LoadRequest> findByCustomerId(Long customerId);
//    List<LoadRequest> findByStatus(String status);
//    
//    @Query("SELECT lr FROM LoadRequest lr WHERE lr.customer.id = :customerId ORDER BY lr.createdAt DESC")
//    List<LoadRequest> findRecentByCustomerId(@Param("customerId") Long customerId);
//    
//    @Query("SELECT lr FROM LoadRequest lr WHERE lr.status = 'PENDING' ORDER BY lr.createdAt ASC")
//    List<LoadRequest> findPendingRequests();
//    
//    @Query("SELECT COUNT(lr) FROM LoadRequest lr WHERE lr.status = :status")
//    Long countByStatus(@Param("status") String status);
//	void save(String loadRequest);
//}
@Repository
public interface LoadRequestRepository extends JpaRepository<LoadRequest, String> {

    List<LoadRequest> findByStatus(String status);

    @Query("SELECT lr FROM LoadRequest lr WHERE lr.status = 'PENDING'")
    List<LoadRequest> findPendingRequests();

	List<LoadRequest> findByCustomerId(Long customerId);

	long countByStatus(String string);

	Optional<LoadRequest> findByLoadRequestId(String loadRequestId);

	
}
