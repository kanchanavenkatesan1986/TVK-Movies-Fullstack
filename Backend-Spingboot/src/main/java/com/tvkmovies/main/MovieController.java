package com.tvkmovies.main;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/movies")
@CrossOrigin("*")
public class MovieController {

    @Autowired
    MovieService service;

    // 🔹 POST - Save Movie
    @PostMapping("/post")
    public String addMovie(@RequestBody Movies movie) {
        return service.saveMovie(movie);
    }

    // 🔹 GET - All Movies
    @GetMapping("/getall")
    public List<Movies> getAllMovies() {
        return service.getAllMovies();
    }

    // 🔹 GET - By ID
    @GetMapping("/get/{id}")
    public Movies getMovie(@PathVariable Long id) {
        return service.getMovieById(id);
    }

    // 🔹 PUT - Update
    @PutMapping("/put/{id}")
    public Movies updateMovie(@PathVariable Long id, @RequestBody Movies movie) {
        return service.updateMovie(id, movie);
    }

    // 🔹 DELETE
    @DeleteMapping("/delete/{id}")
    public String deleteMovie(@PathVariable Long id) {
        return service.deleteMovie(id);
    }
}