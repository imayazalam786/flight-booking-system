package com.example.flightbooking.repository;

import com.example.flightbooking.model.Booking;
import com.example.flightbooking.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {
    List<Booking> findAllByUser(User user);
}
