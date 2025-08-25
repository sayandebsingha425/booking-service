package com.example.bookingservice.client;

import com.example.bookingservice.dto.EventDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

// The name "EVENT-SERVICE" must match the name registered in Eureka
@FeignClient(name = "EVENT-SERVICE")
public interface EventServiceClient {

    // Calls the event-service to get details of a specific event
    @GetMapping("/api/events/{eventId}")
    EventDTO getEventById(@PathVariable("eventId") Long eventId);

    // Calls the internal endpoint we created in event-service
    @PostMapping("/api/events/internal/{eventId}/update-seats")
    void updateBookedSeats(@PathVariable("eventId") Long eventId, @RequestBody Map<String, Integer> payload);
}