package com.example.bookingservice.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;


@Entity
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long eventId; // To link with an event

    private Long userId; // The user who made the booking

    private int seatsBooked;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getEventId() {
		return eventId;
	}

	public void setEventId(Long eventId) {
		this.eventId = eventId;
	}

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	public int getSeatsBooked() {
		return seatsBooked;
	}

	public void setSeatsBooked(int seatsBooked) {
		this.seatsBooked = seatsBooked;
	}

	public Booking(Long id, Long eventId, Long userId, int seatsBooked) {
		super();
		this.id = id;
		this.eventId = eventId;
		this.userId = userId;
		this.seatsBooked = seatsBooked;
	}

	public Booking() {
		super();
		// TODO Auto-generated constructor stub
	}
    
    
}