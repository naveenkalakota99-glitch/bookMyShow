package com.example.moviebooking.dto;

import javax.validation.constraints.*;
import java.time.LocalDateTime;

public class BookingRequest {
    @NotNull private Long movieId;
    @NotBlank private String customerName;
    @NotNull @Future private LocalDateTime showTime;
    @NotBlank private String seatNumber;

    public Long getMovieId() { return movieId; }
    public void setMovieId(Long movieId) { this.movieId = movieId; }
    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }
    public LocalDateTime getShowTime() { return showTime; }
    public void setShowTime(LocalDateTime showTime) { this.showTime = showTime; }
    public String getSeatNumber() { return seatNumber; }
    public void setSeatNumber(String seatNumber) { this.seatNumber = seatNumber; }
}
