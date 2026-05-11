package com.example.cinemabooking.controller;

import com.example.cinemabooking.entity.ShowTime;
import com.example.cinemabooking.entity.Seat;
import com.example.cinemabooking.service.ShowTimeService;
import com.example.cinemabooking.repository.SeatRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import java.util.List;

@Controller
@RequestMapping("/showtimes")
public class ShowTimeController {

    @Autowired
    private ShowTimeService showTimeService;

    @Autowired
    private SeatRepository seatRepository;

    @GetMapping
    public String listShowTimes(Model model) {
        model.addAttribute("showTimes", showTimeService.getAllShowTimes());
        return "showtimes/list";
    }

    @GetMapping("/{id}")
    public String viewShowTime(@PathVariable Long id, Model model) {
        ShowTime showTime = showTimeService.getShowTimeById(id);
        if (showTime == null) {
            return "redirect:/showtimes";
        }

        List<Seat> seats = seatRepository.findByShowTime(showTime);
        model.addAttribute("showTime", showTime);
        model.addAttribute("seats", seats);
        return "showtimes/detail";
    }
}
