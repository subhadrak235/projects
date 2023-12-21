package com.supraja.exercise.flightBooking.jpa;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.supraja.exercise.flightBooking.model.FlightDetails;

@Repository
public interface FlightRepository extends  JpaRepository<FlightDetails,String>
{

}


