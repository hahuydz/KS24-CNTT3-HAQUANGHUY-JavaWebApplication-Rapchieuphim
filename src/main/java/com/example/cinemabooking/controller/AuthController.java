package com.example.cinemabooking.controller;

import com.example.cinemabooking.entity.User;

import com.example.cinemabooking.service.UserService;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.security.core.Authentication;

import org.springframework.stereotype.Controller;

import org.springframework.ui.Model;

import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.web.bind.annotation.ModelAttribute;

import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class AuthController {

    @Autowired
    private UserService userService;

    @GetMapping("/")
    public String home(){

        return "home";
    }

    @GetMapping("/login")
    public String loginPage(){

        return "login";
    }

    @GetMapping("/register")
    public String registerPage(
            Model model
    ){

        model.addAttribute(
                "user",
                new User()
        );

        return "register";
    }

    @PostMapping("/register")
    public String register(@ModelAttribute User user, Model model) {
        try {
            // Backend validation
            if (user.getUsername() == null || user.getUsername().trim().isEmpty() ||
                user.getEmail() == null || user.getEmail().trim().isEmpty() ||
                user.getPassword() == null || user.getPassword().trim().isEmpty() ||
                user.getFullName() == null || user.getFullName().trim().isEmpty() ||
                user.getPhoneNumber() == null || user.getPhoneNumber().trim().isEmpty()) {
                model.addAttribute("errorMessage", "Vui lòng điền đầy đủ thông tin.");
                model.addAttribute("user", user);
                return "register";
            }
            if (!user.getEmail().matches("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$")) {
                model.addAttribute("errorMessage", "Email không hợp lệ.");
                model.addAttribute("user", user);
                return "register";
            }
            if (!user.getPhoneNumber().matches("^0[0-9]{9,10}$")) {
                model.addAttribute("errorMessage", "Số điện thoại không hợp lệ.");
                model.addAttribute("user", user);
                return "register";
            }
            if (user.getPassword().length() < 6) {
                model.addAttribute("errorMessage", "Mật khẩu phải từ 6 ký tự trở lên.");
                model.addAttribute("user", user);
                return "register";
            }
            userService.register(user);
            return "redirect:/login";
        } catch (RuntimeException ex) {
            model.addAttribute("errorMessage", ex.getMessage());
            model.addAttribute("user", user);
            return "register";
        }
    }

    @GetMapping("/redirect")
    public String redirectByRole(
            Authentication authentication
    ){

        String role =
                authentication
                        .getAuthorities()
                        .iterator()
                        .next()
                        .getAuthority();

        if(role.equals("ROLE_ADMIN")){

            return "redirect:/admin/dashboard";
        }

        if(role.equals("ROLE_STAFF")){

            return "redirect:/staff/dashboard";
        }

        return "redirect:/user/profile";
    }
}