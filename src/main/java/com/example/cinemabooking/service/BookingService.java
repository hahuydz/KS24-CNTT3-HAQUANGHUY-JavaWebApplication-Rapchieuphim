package com.example.cinemabooking.service;

import com.example.cinemabooking.entity.Booking;
import com.example.cinemabooking.entity.Seat;
import com.example.cinemabooking.entity.User;
import com.example.cinemabooking.repository.BookingRepository;
import com.example.cinemabooking.repository.SeatRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private SeatRepository seatRepository;

    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    public Booking getBookingById(Long id) {
        return bookingRepository.findById(id).orElse(null);
    }

    public List<Booking> getUserBookings(User user) {
        return bookingRepository.findByUser(user);
    }

    public List<Booking> getConfirmedBookings(User user) {
        return bookingRepository.findByUserAndStatus(user, "CONFIRMED");
    }

    @Transactional
    public Booking createBooking(Booking booking) {
        // Validate seats availability
        List<Seat> seats = booking.getSeats();
        for (Seat seat : seats) {
            Seat dbSeat = seatRepository.findById(seat.getId()).orElse(null);
            if (dbSeat == null || !dbSeat.getStatus().equals("AVAILABLE")) {
                throw new RuntimeException("Seat " + seat.getSeatNumber() + " is not available");
            }
        }

        // Create booking in PENDING status
        booking.setStatus("PENDING");
        booking.setBookingTime(LocalDateTime.now());
        booking.setTransactionId(generateTransactionId());

        Booking savedBooking = bookingRepository.save(booking);

        return savedBooking;
    }

    @Transactional
    public Booking confirmBooking(Long bookingId, String paymentMethod) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        if (!booking.getStatus().equals("PENDING")) {
            throw new RuntimeException("Booking is not in PENDING status");
        }

        // Lock and check seats again before confirming
        List<Seat> seats = booking.getSeats();
        for (Seat seat : seats) {
            Seat dbSeat = seatRepository.findById(seat.getId()).orElseThrow(
                    () -> new RuntimeException("Seat not found")
            );

            if (!dbSeat.getStatus().equals("AVAILABLE")) {
                // Rollback: Cancel the booking
                cancelBooking(bookingId);
                throw new RuntimeException("Seat " + dbSeat.getSeatNumber() + " was booked by another user. Booking cancelled.");
            }

            // Mark seat as BOOKED
            dbSeat.setStatus("BOOKED");
            seatRepository.save(dbSeat);
        }

        // Confirm booking
        booking.setStatus("CONFIRMED");
        booking.setPaymentMethod(paymentMethod);
        booking.setPaymentTime(LocalDateTime.now());

        return bookingRepository.save(booking);
    }

    @Transactional
    public void cancelBooking(Long bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        // Release seats
        for (Seat seat : booking.getSeats()) {
            Seat dbSeat = seatRepository.findById(seat.getId()).orElse(null);
            if (dbSeat != null) {
                dbSeat.setStatus("AVAILABLE");
                seatRepository.save(dbSeat);
            }
        }

        booking.setStatus("CANCELLED");
        bookingRepository.save(booking);
    }

    public void delete(Long id) {
        Booking booking = bookingRepository.findById(id).orElse(null);
        if (booking != null && booking.getStatus().equals("PENDING")) {
            cancelBooking(id);
        }
    }

    private String generateTransactionId() {
        return "TX_" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }
}

