package com.example.cinemabooking.service;

import com.example.cinemabooking.entity.ShowTime;
import com.example.cinemabooking.entity.Room;
import com.example.cinemabooking.entity.Seat;
import com.example.cinemabooking.repository.ShowTimeRepository;
import com.example.cinemabooking.repository.SeatRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ShowTimeService {

    @Autowired
    private ShowTimeRepository showTimeRepository;

    @Autowired
    private SeatRepository seatRepository;

    @Autowired
    private RoomService roomService;

    public List<ShowTime> getAllShowTimes() {
        return showTimeRepository.findAll();
    }

    public ShowTime getShowTimeById(Long id) {
        return showTimeRepository.findById(id).orElse(null);
    }

    public List<ShowTime> getShowTimesByRoom(Long roomId) {
        Room room = roomService.getRoomById(roomId);
        return showTimeRepository.findByRoom(room);
    }

    public boolean hasRoomConflict(Room room, LocalDateTime startTime, LocalDateTime endTime) {
        List<ShowTime> conflicts = showTimeRepository.findConflictingShowTimes(room, startTime, endTime);
        for (ShowTime conflict : conflicts) {
            LocalDateTime conflictEndTime = conflict.getEndTime();
            LocalDateTime cleaningEndTime = conflictEndTime.plusMinutes(room.getCleaningTimeMinutes());
            
            if (startTime.isBefore(cleaningEndTime)) {
                return true;
            }
        }
        return false;
    }

    public ShowTime save(ShowTime showTime) {
        // Check for room conflicts
        Room room = showTime.getRoom();
        LocalDateTime startTime = showTime.getStartTime();
        LocalDateTime endTime = showTime.getEndTime();

        if (hasRoomConflict(room, startTime, endTime)) {
            throw new RuntimeException("Room conflict: The room is already booked during this time period");
        }

        ShowTime saved = showTimeRepository.save(showTime);
        
        // Create seats for this showtime
        createSeatsForShowTime(saved);
        
        return saved;
    }

    public void createSeatsForShowTime(ShowTime showTime) {
        Room room = showTime.getRoom();
        Integer totalSeats = room.getTotalSeats();
        
        // Create seats (A1-A10, B1-B10, C1-C10, etc.)
        int rows = (totalSeats + 9) / 10; // 10 seats per row
        int seatCount = 0;
        
        for (int row = 0; row < rows && seatCount < totalSeats; row++) {
            char rowChar = (char) ('A' + row);
            for (int col = 1; col <= 10 && seatCount < totalSeats; col++) {
                String seatNumber = String.valueOf(rowChar) + col;
                Seat seat = new Seat(showTime, seatNumber, "NORMAL");
                seatRepository.save(seat);
                seatCount++;
            }
        }
        
        showTime.setAvailableSeats(totalSeats);
        showTimeRepository.save(showTime);
    }

    public void delete(Long id) {
        showTimeRepository.deleteById(id);
    }
}
