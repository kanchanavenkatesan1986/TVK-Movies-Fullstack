package com.tvkmovies.main;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MovieService {

    @Autowired
    private MovieRepository repo;

    // 🔹 Save Movie
    public String saveMovie(Movies movie) {
        repo.save(movie);
        return "Movies add!!!!!!!!!!!!!";
    }

    // 🔹 Get All Movies
    public List<Movies> getAllMovies() {
        return repo.findAll();
    }

    // 🔹 Get Movie by ID
    public Movies getMovieById(Long id) {
        return repo.findById(id).orElse(null);
    }

    // 🔹 Update Movie
    public Movies updateMovie(Long id, Movies movie) {
        Movies existing = repo.findById(id).orElse(null);

        if(existing != null) {
            existing.setTitle(movie.getTitle());
            existing.setImage(movie.getImage());
            existing.setRelease(movie.getRelease());
            existing.setLanguage(movie.getLanguage());
            existing.setYear(movie.getYear());
            existing.setCategory(movie.getCategory());
            existing.setDuration(movie.getDuration());
            existing.setDirector(movie.getDirector());
            existing.setStarring(movie.getStarring());
            existing.setStory(movie.getStory());
            existing.setP460(movie.getP460());
            existing.setP720(movie.getP720());
            existing.setP1080(movie.getP1080());

            return repo.save(existing);
        }
        return null;
    }

    // 🔹 Delete Movie
    public String deleteMovie(Long id) {
        repo.deleteById(id);
        return "Movie deleted successfully";
    }
}