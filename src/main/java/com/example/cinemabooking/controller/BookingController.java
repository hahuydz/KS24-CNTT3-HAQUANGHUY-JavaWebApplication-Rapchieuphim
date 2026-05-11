package com.example.cinemabooking.controller;

import com.example.cinemabooking.entity.Booking;
import com.example.cinemabooking.entity.Seat;
import com.example.cinemabooking.entity.ShowTime;
import com.example.cinemabooking.entity.User;
import com.example.cinemabooking.repository.SeatRepository;
import com.example.cinemabooking.repository.UserRepository;
import com.example.cinemabooking.service.BookingService;
import com.example.cinemabooking.service.ShowTimeService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/user/bookings")
public class BookingController {

    @Autowired
    private BookingService bookingService;

    @Autowired
    private ShowTimeService showTimeService;

    @Autowired
    private SeatRepository seatRepository;

    @Autowired
    private UserRepository userRepository;

    // =====================================================
    // LIST USER BOOKINGS
    // =====================================================

    @GetMapping
    public String myBookings(Authentication authentication, Model model) {

        if (authentication == null) {
            return "redirect:/login";
        }

        String loginValue = authentication.getName();

        User user = userRepository.findByUsername(loginValue);

        // fallback login bằng email
        if (user == null) {
            user = userRepository.findByEmail(loginValue);
        }

        if (user == null) {
            return "redirect:/login";
        }

        List<Booking> bookings = bookingService.getUserBookings(user);

        model.addAttribute("bookings", bookings);

        return "user/bookings";
    }

    // =====================================================
    // CREATE BOOKING PAGE
    // =====================================================

    @GetMapping("/create/{showtimeId}")
    public String createBooking(
            @PathVariable Long showtimeId,
            Model model
    ) {

        ShowTime showTime = showTimeService.getShowTimeById(showtimeId);

        if (showTime == null) {
            return "redirect:/user/bookings";
        }

        List<Seat> seats = seatRepository.findByShowTime(showTime);

        // Auto create seats if empty
        if (seats == null || seats.isEmpty()) {

            showTimeService.createSeatsForShowTime(showTime);

            seats = seatRepository.findByShowTime(showTime);
        }

        model.addAttribute("showTime", showTime);
        model.addAttribute("seats", seats);

        return "user/booking-create";
    }

    // =====================================================
    // CONFIRM BOOKING
    // =====================================================

    @PostMapping("/confirm")
    public String confirmBooking(
            @RequestParam Long showtimeId,
            @RequestParam List<Long> seatIds,
            @RequestParam String paymentMethod,
            Authentication authentication,
            Model model
    ) {

        try {

            // =========================
            // CHECK LOGIN
            // =========================

            if (authentication == null) {
                return "redirect:/login";
            }

            String loginValue = authentication.getName();

            System.out.println("LOGIN USER = " + loginValue);

            // =========================
            // FIND USER
            // =========================

            User user = userRepository.findByUsername(loginValue);

            if (user == null) {
                user = userRepository.findByEmail(loginValue);
            }

            if (user == null) {
                throw new RuntimeException("User not found");
            }

            // =========================
            // FIND SHOWTIME
            // =========================

            ShowTime showTime =
                    showTimeService.getShowTimeById(showtimeId);

            if (showTime == null) {
                throw new RuntimeException("Showtime not found");
            }

            // =========================
            // FIND SEATS
            // =========================

            List<Seat> selectedSeats =
                    seatRepository.findAllById(seatIds);

            if (selectedSeats.isEmpty()) {
                throw new RuntimeException("No seats selected");
            }

            // =========================
            // CREATE BOOKING
            // =========================

            Booking booking = new Booking();

            booking.setUser(user);

            booking.setShowTime(showTime);

            booking.setSeats(selectedSeats);

            Double totalPrice =
                    selectedSeats.size() * showTime.getPrice();

            booking.setTotalPrice(totalPrice);

            // =========================
            // SAVE BOOKING
            // =========================

            Booking pendingBooking =
                    bookingService.createBooking(booking);

            bookingService.confirmBooking(
                    pendingBooking.getId(),
                    paymentMethod
            );

            return "redirect:/user/bookings?success";

        } catch (Exception e) {

            e.printStackTrace();

            return "redirect:/user/bookings?error="
                    + e.getMessage();
        }
    }

    // =====================================================
    // CANCEL BOOKING
    // =====================================================

    @PostMapping("/cancel/{id}")
    public String cancelBooking(@PathVariable Long id, Model model) {
        Booking booking = bookingService.getBookingById(id);
        if (booking == null) {
            return "redirect:/user/bookings?error=Booking not found";
        }
        // Only allow cancel if showtime is more than 24h away
        if (booking.getShowTime().getStartTime().isBefore(java.time.LocalDateTime.now().plusHours(24))) {
            return "redirect:/user/bookings?error=Chỉ được hủy vé trước 24h so với giờ chiếu!";
        }
        bookingService.cancelBooking(id);
        return "redirect:/user/bookings?success=Đã hủy vé thành công!";
    }

    // =====================================================
    // BOOKING DETAIL
    // =====================================================

    @GetMapping("/{id}")
    public String viewBooking(
            @PathVariable Long id,
            Model model
    ) {

        Booking booking = bookingService.getBookingById(id);

        if (booking == null) {
            return "redirect:/user/bookings";
        }

        model.addAttribute("booking", booking);

        return "user/booking-detail";
    }
}