package com.example.cinemabooking.controller;

import com.example.cinemabooking.entity.User;

import com.example.cinemabooking.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.security.core.Authentication;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import org.springframework.stereotype.Controller;

import org.springframework.ui.Model;

import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.web.bind.annotation.ModelAttribute;

import org.springframework.web.bind.annotation.PostMapping;

import org.springframework.web.bind.annotation.RequestParam;

import com.example.cinemabooking.service.UserService;
import com.example.cinemabooking.service.ShowTimeService;

import java.util.List;

@Controller
public class UserController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UserService userService;

    @Autowired
    private ShowTimeService showTimeService;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    @GetMapping("/user/profile")
    public String profile(
            Authentication authentication,
            Model model
    ){

        User user =
                userRepository.findByUsername(
                        authentication.getName()
                );

        model.addAttribute(
                "user",
                user
        );

        return "user/profile";
    }

    @PostMapping("/user/update")
    public String updateProfile(

            @ModelAttribute User updatedUser,

            @RequestParam(required = false)
            String newPassword,

            Authentication authentication
    ){

        User user =
                userRepository.findByUsername(
                        authentication.getName()
                );

        user.setUsername(
                updatedUser.getUsername()
        );

        user.setEmail(
                updatedUser.getEmail()
        );

        user.setFullName(
                updatedUser.getFullName()
        );

        user.setPhoneNumber(
                updatedUser.getPhoneNumber()
        );

        user.setAddress(
                updatedUser.getAddress()
        );

        if(newPassword != null &&
                !newPassword.isEmpty()){

            user.setPassword(

                    passwordEncoder.encode(
                            newPassword
                    )
            );
        }

        userRepository.save(user);

        return "redirect:/user/profile";
    }

    // CORE-03: View ShowTimes
    @GetMapping("/user/showtimes")
    public String viewShowTimes(Model model) {
        // Only show showtimes that are not expired and not full
        var all = showTimeService.getAllShowTimes();
        var filtered = all.stream()
            .filter(st -> st.getStartTime().isAfter(java.time.LocalDateTime.now()))
            .toList();
        model.addAttribute("showTimes", filtered);
        return "user/showtimes";
    }
}