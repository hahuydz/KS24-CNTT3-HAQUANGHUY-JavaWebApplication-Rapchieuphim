package com.example.cinemabooking.repository;

import com.example.cinemabooking.entity.ShowTime;
import com.example.cinemabooking.entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.time.LocalDateTime;
import java.util.List;

public interface ShowTimeRepository extends JpaRepository<ShowTime, Long> {
    List<ShowTime> findByRoom(Room room);
    
    @Query("SELECT s FROM ShowTime s WHERE s.room = :room AND " +
           "((s.startTime <= :endTime AND s.endTime >= :startTime))")
    List<ShowTime> findConflictingShowTimes(
            @Param("room") Room room,
            @Param("startTime") LocalDateTime startTime,
            @Param("endTime") LocalDateTime endTime
    );
    
    List<ShowTime> findByStatus(String status);
}
