package com.example.bookingservice.dto;

// Using a record for a simple, immutable DTO
public record EventDTO(
    Long id,
    String name,
    int totalSeats,
    int bookedSeats
) {}