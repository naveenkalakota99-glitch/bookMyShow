package com.example.moviebooking.controller;

import com.example.moviebooking.dto.BookingRequest;
import com.example.moviebooking.entity.Booking;
import com.example.moviebooking.service.BookingService;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/bookings")
@CrossOrigin
public class BookingController {

    private final BookingService service;

    public BookingController(BookingService service) {
        this.service = service;
    }

    @PostMapping
    public Booking book(@Valid @RequestBody BookingRequest request) {
        return service.book(request);

    }

    @GetMapping("/history")
    public List<Booking> history(@RequestParam String customerName) {
        return service.history(customerName);
    }

    @PutMapping("/{id}/cancel")
    public Booking cancel(@PathVariable Long id) {
        return service.cancel(id);
    }
}
