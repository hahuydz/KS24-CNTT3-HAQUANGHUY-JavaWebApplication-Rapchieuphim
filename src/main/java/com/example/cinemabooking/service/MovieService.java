package com.example.cinemabooking.service;

import com.example.cinemabooking.entity.Movie;

import com.example.cinemabooking.repository.MovieRepository;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MovieService {

    @Autowired
    private MovieRepository movieRepository;

    public List<Movie> getAllMovies(){

        return movieRepository.findAll();
    }

    public List<Movie> getActiveMovies(){

        return movieRepository.findByActive(true);
    }

    public Movie getMovieById(Long id){

        return movieRepository.findById(id).orElse(null);
    }

    public void save(Movie movie){

        movieRepository.save(movie);
    }

    public void delete(Long id){

        movieRepository.deleteById(id);
    }
}