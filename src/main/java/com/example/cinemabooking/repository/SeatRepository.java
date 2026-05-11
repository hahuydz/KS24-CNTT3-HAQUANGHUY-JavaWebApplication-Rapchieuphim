package com.example.cinemabooking.repository;

import com.example.cinemabooking.entity.Seat;
import com.example.cinemabooking.entity.ShowTime;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface SeatRepository extends JpaRepository<Seat, Long> {
    List<Seat> findByShowTime(ShowTime showTime);
    Seat findByShowTimeAndSeatNumber(ShowTime showTime, String seatNumber);
    List<Seat> findByShowTimeAndStatus(ShowTime showTime, String status);
}
