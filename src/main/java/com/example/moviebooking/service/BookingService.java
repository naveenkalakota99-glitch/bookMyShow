package com.example.moviebooking.service;

import com.example.moviebooking.dto.BookingRequest;
import com.example.moviebooking.entity.*;
import com.example.moviebooking.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class BookingService {
    private final BookingRepository bookings;
    private final MovieRepository movies;
    public BookingService(BookingRepository bookings, MovieRepository movies) {
        this.bookings = bookings; this.movies = movies;
    }

    @Transactional
    public Booking book(BookingRequest request) {
        Movie movie = movies.findById(request.getMovieId())
            .orElseThrow(() -> new IllegalArgumentException("Movie not found"));
        if (!movie.isActive()) throw new IllegalArgumentException("Movie is not available");
        if (bookings.existsByShowTimeAndSeatNumberAndStatus(
                request.getShowTime(), request.getSeatNumber(), "CONFIRMED")) {
            throw new IllegalArgumentException("Seat is already booked for this show");
        }
        Booking booking = new Booking();
        booking.setMovie(movie);
        booking.setCustomerName(request.getCustomerName());
        booking.setShowTime(request.getShowTime());
        booking.setSeatNumber(request.getSeatNumber().toUpperCase());
        booking.setAmount(movie.getTicketPrice());
        booking.setStatus("CONFIRMED");
        return bookings.save(booking);
    }

    public List<Booking> history(String customerName) {
        return bookings.findByCustomerNameIgnoreCase(customerName);
    }

    @Transactional
    public Booking cancel(Long id) {
        Booking booking = bookings.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Booking not found"));
        if ("CANCELLED".equals(booking.getStatus()))
            throw new IllegalArgumentException("Booking is already cancelled");
        booking.setStatus("CANCELLED");
        return bookings.save(booking);
    }
}
