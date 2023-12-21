package com.springframework.flightApplication.flightapplication.model;

import java.time.LocalDate;
import java.time.LocalTime;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class FlightDetails {
		@Id
		private String sourceCity;
		private String destinationCity;
		private LocalDate departureDate;
	}
