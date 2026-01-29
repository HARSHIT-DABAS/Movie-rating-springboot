package com.example.moviereview.service;

import com.example.moviereview.model.Movie;
import com.example.moviereview.repository.MovieRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MovieService {

    private final MovieRepository movieRepository;

    public MovieService(MovieRepository movieRepository) {
        this.movieRepository = movieRepository;
    }

    // CREATE
    public Movie addMovie(Movie movie) {
        return movieRepository.save(movie);
    }

    // READ ALL
    public List<Movie> getAllMovies() {
        return movieRepository.findAll();
    }

    // READ BY ID
    public Movie getMovieById(Long id) {
        return movieRepository.findById(id).orElse(null);
    }

    // UPDATE
    public Movie updateMovie(Long id, Movie updatedMovie) {
        Movie movie = movieRepository.findById(id).orElse(null);

        if (movie != null) {
            movie.setTitle(updatedMovie.getTitle());
            movie.setGenre(updatedMovie.getGenre());
            movie.setRating(updatedMovie.getRating());
            movie.setReview(updatedMovie.getReview());
            return movieRepository.save(movie);
        }
        return null;
    }

    // DELETE
    public void deleteMovie(Long id) {
        movieRepository.deleteById(id);
    }
}
