package com.example.cinemabooking.repository;

import com.example.cinemabooking.entity.Booking;
import com.example.cinemabooking.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {
    List<Booking> findByUser(User user);
    List<Booking> findByStatus(String status);
    List<Booking> findByUserAndStatus(User user, String status);
}
