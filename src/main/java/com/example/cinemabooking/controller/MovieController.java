package com.example.cinemabooking.controller;

import com.example.cinemabooking.entity.Movie;

import com.example.cinemabooking.service.MovieService;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Controller;

import org.springframework.ui.Model;

import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.web.bind.annotation.ModelAttribute;

import org.springframework.web.bind.annotation.PostMapping;

import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin/movies")
public class MovieController {

    @Autowired
    private MovieService movieService;

    @GetMapping
    public String movies(
            Model model
    ){

        model.addAttribute(
                "movies",
                movieService.getAllMovies()
        );

        model.addAttribute(
                "movie",
                new Movie()
        );

        return "admin/movies";
    }

    @PostMapping("/save")
    public String saveMovie(
            @ModelAttribute Movie movie
    ){

        movieService.save(movie);

        return "redirect:/admin/movies";
    }
}