package com.example.cinemabooking.controller;

import com.example.cinemabooking.entity.ShowTime;
import com.example.cinemabooking.service.ShowTimeService;
import com.example.cinemabooking.service.MovieService;
import com.example.cinemabooking.service.RoomService;
import com.example.cinemabooking.service.BookingService;
import com.example.cinemabooking.repository.BookingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;

import com.example.cinemabooking.entity.Booking;

@Controller
@RequestMapping("/staff")
public class StaffController {

    @Autowired
    private ShowTimeService showTimeService;

    @Autowired
    private MovieService movieService;

    @Autowired
    private RoomService roomService;

    @Autowired
    private BookingRepository bookingRepository;

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        long pendingBookings = bookingRepository.findByStatus("PENDING").size();
        long confirmedBookings = bookingRepository.findByStatus("CONFIRMED").size();
        model.addAttribute("pendingBookings", pendingBookings);
        model.addAttribute("confirmedBookings", confirmedBookings);
        return "staff/dashboard";
    }

    // CORE-05: Staff manage ShowTimes
    @GetMapping("/showtimes")
    public String showTimes(Model model) {
        model.addAttribute("showTimes", showTimeService.getAllShowTimes());
        model.addAttribute("movies", movieService.getAllMovies());
        model.addAttribute("rooms", roomService.getAllRooms());
        model.addAttribute("showTime", new ShowTime());
        return "staff/showtimes";
    }

    @PostMapping("/showtimes/save")
    public String saveShowTime(@ModelAttribute ShowTime showTime) {
        try {
            showTimeService.save(showTime);
            return "redirect:/staff/showtimes";
        } catch (RuntimeException e) {
            return "redirect:/staff/showtimes?error=" + e.getMessage();
        }
    }

    // CORE-06: Staff view bookings
    @GetMapping("/bookings")
    public String viewBookings(Model model) {
        List<Booking> bookings = bookingRepository.findAll();
        model.addAttribute("bookings", bookings);
        return "staff/bookings";
    }

    @GetMapping("/bookings/{id}")
    public String viewBookingDetail(@PathVariable Long id, Model model) {
        Booking booking = bookingRepository.findById(id).orElse(null);
        if (booking == null) {
            return "redirect:/staff/bookings";
        }
        model.addAttribute("booking", booking);
        return "staff/booking-detail";
    }
}
