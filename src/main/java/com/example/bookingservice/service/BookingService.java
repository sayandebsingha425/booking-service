package com.example.bookingservice.service;

import com.example.bookingservice.client.EventServiceClient;
import com.example.bookingservice.dto.EventDTO;
import com.example.bookingservice.entity.Booking;
import com.example.bookingservice.exception.BookingNotFoundException;
import com.example.bookingservice.exception.NotEnoughSeatsException;
import com.example.bookingservice.repository.BookingRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Map;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final EventServiceClient eventServiceClient;

    public BookingService(BookingRepository bookingRepository, EventServiceClient eventServiceClient) {
		super();
		this.bookingRepository = bookingRepository;
		this.eventServiceClient = eventServiceClient;
	}

 // In booking-service's BookingService.java

    @Transactional
    public Booking createBooking(Long eventId, Long userId, int seats) {
        // 1. Directly call the Event Service to reserve seats.
        // If it fails (e.g., not enough seats), the Feign client will throw an exception
        // which our GlobalExceptionHandler will catch, stopping the process.
        eventServiceClient.updateBookedSeats(eventId, Map.of("seats", seats));

        // 2. If the above call succeeds, we can safely create the booking.
        Booking booking = new Booking();
        booking.setEventId(eventId);
        booking.setUserId(userId);
        booking.setSeatsBooked(seats);
        return bookingRepository.save(booking);
    }
    
 // Add this method to your BookingService class

    public List<Booking> getBookingsForUser(Long userId) {
        return bookingRepository.findByUserId(userId);
    }

    // Don't forget to update cancelBooking to send a negative number
    @Transactional
    public void cancelBooking(Long bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new BookingNotFoundException("Booking not found with ID: " + bookingId));

        int seatsToFreeUp = booking.getSeatsBooked();
        // No logic change here, this is still correct
        eventServiceClient.updateBookedSeats(booking.getEventId(), Map.of("seats", -seatsToFreeUp));

        bookingRepository.deleteById(bookingId);
    }
}