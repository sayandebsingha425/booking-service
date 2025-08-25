package com.example.bookingservice.controller;

import com.example.bookingservice.entity.Booking;
import com.example.bookingservice.service.BookingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
		super();
		this.bookingService = bookingService;
	}

	// This DTO could be a nested static class or a separate file
    public record BookingRequest(Long userId, int seats) {}

    @PostMapping("/event/{eventId}")
    public ResponseEntity<Booking> createBooking(
            @PathVariable Long eventId,
            @RequestBody BookingRequest request) {
        Booking newBooking = bookingService.createBooking(eventId, request.userId(), request.seats());
        return ResponseEntity.ok(newBooking);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Booking>> getUserBookings(@PathVariable Long userId) {
        return ResponseEntity.ok(bookingService.getBookingsForUser(userId));
    }
    


    @DeleteMapping("/{bookingId}")
    public ResponseEntity<Void> cancelBooking(@PathVariable Long bookingId) {
        bookingService.cancelBooking(bookingId);
        // HTTP 204 No Content is a standard successful response for DELETE
        return ResponseEntity.noContent().build();
    }
}