package com.example.moviebooking.service;

import com.example.moviebooking.entity.Movie;
import com.example.moviebooking.repository.MovieRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MovieService {
    private final MovieRepository repository;
    public MovieService(MovieRepository repository) { this.repository = repository; }

    public List<Movie> getMovies() { return repository.findByActiveTrue(); }
    public List<Movie> search(String title) { return repository.findByTitleContainingIgnoreCaseAndActiveTrue(title); }
    public Movie add(Movie movie) { return repository.save(movie); }
    public Movie update(Long id, Movie input) {
        Movie movie = repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Movie not found"));
        movie.setTitle(input.getTitle()); movie.setLanguage(input.getLanguage());
        movie.setGenre(input.getGenre()); movie.setTicketPrice(input.getTicketPrice());
        movie.setActive(input.isActive());
        return repository.save(movie);
    }
    public void delete(Long id) {
        Movie movie = repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Movie not found"));
        movie.setActive(false); repository.save(movie);
    }
}
