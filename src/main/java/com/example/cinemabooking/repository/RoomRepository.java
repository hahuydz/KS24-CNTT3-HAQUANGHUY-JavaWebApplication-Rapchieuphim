package com.example.cinemabooking.repository;

import com.example.cinemabooking.entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface RoomRepository extends JpaRepository<Room, Long> {
    Room findByRoomNumber(String roomNumber);
    List<Room> findByActive(boolean active);
}
