package com.example.cinemabooking.controller;

import com.example.cinemabooking.entity.ShowTime;
import com.example.cinemabooking.entity.Movie;
import com.example.cinemabooking.entity.Room;
import com.example.cinemabooking.service.ShowTimeService;
import com.example.cinemabooking.service.MovieService;
import com.example.cinemabooking.service.RoomService;
import com.example.cinemabooking.repository.UserRepository;
import com.example.cinemabooking.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private ShowTimeService showTimeService;

    @Autowired
    private MovieService movieService;

    @Autowired
    private RoomService roomService;

    @Autowired
    private UserRepository userRepository;

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("totalMovies", movieService.getAllMovies().size());
        model.addAttribute("totalShowTimes", showTimeService.getAllShowTimes().size());
        model.addAttribute("totalCustomers", userRepository.findByRole("CUSTOMER").size());
        model.addAttribute("totalStaff", userRepository.findByRole("STAFF").size());
        return "admin/dashboard";
    }

    // CORE-05: Manage ShowTimes
    @GetMapping("/showtimes")
    public String showTimes(Model model) {
        model.addAttribute("showTimes", showTimeService.getAllShowTimes());
        model.addAttribute("movies", movieService.getAllMovies());
        model.addAttribute("rooms", roomService.getAllRooms());
        model.addAttribute("showTime", new ShowTime());
        return "admin/showtimes";
    }

    @PostMapping("/showtimes/save")
    public String saveShowTime(@ModelAttribute ShowTime showTime) {
        try {
            showTimeService.save(showTime);
            return "redirect:/admin/showtimes";
        } catch (RuntimeException e) {
            return "redirect:/admin/showtimes?error=" + e.getMessage();
        }
    }

    @GetMapping("/showtimes/delete/{id}")
    public String deleteShowTime(@PathVariable Long id) {
        showTimeService.delete(id);
        return "redirect:/admin/showtimes";
    }

    // CORE-02: User Management
    @GetMapping("/users")
    public String users(Model model) {
        List<User> customers = userRepository.findByRole("CUSTOMER");
        List<User> staff = userRepository.findByRole("STAFF");
        model.addAttribute("customers", customers);
        model.addAttribute("staff", staff);
        return "admin/users";
    }

    @PostMapping("/users/change-role/{id}/{role}")
    public String changeUserRole(@PathVariable Long id, @PathVariable String role) {
        User user = userRepository.findById(id).orElse(null);
        if (user != null) {
            user.setRole(role);
            userRepository.save(user);
        }
        return "redirect:/admin/users";
    }

    @PostMapping("/users/deactivate/{id}")
    public String deactivateUser(@PathVariable Long id) {
        User user = userRepository.findById(id).orElse(null);
        if (user != null) {
            user.setActive(false);
            userRepository.save(user);
        }
        return "redirect:/admin/users";
    }
}