package com.example.moviebooking.repository;

import com.example.moviebooking.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDateTime;
import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {
    boolean existsByShowTimeAndSeatNumberAndStatus(LocalDateTime showTime, String seatNumber, String status);
    List<Booking> findByCustomerNameIgnoreCase(String customerName);
}
