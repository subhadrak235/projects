package com.supraja.exercise.flightBooking.jpa;

import org.springframework.data.jpa.repository.JpaRepository;

import com.supraja.exercise.flightBooking.model.BookingDetails;

public interface BookingDetailsRepository extends JpaRepository<BookingDetails, Integer> {

}
