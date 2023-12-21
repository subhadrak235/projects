package com.supraja.exercise.flightBooking.service;


import com.supraja.exercise.flightBooking.jpa.FlightRepository;
import com.supraja.exercise.flightBooking.model.BookingDetails;
import com.supraja.exercise.flightBooking.model.FlightDetails;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;


@Service
public class FlightBookingService {
	private List<FlightDetails> flightDetails;
	private FlightRepository repository;
	private List<BookingDetails> bookingDetails;
	int sortValue;
	@Autowired
	public FlightBookingService(FlightRepository repository, List<FlightDetails> flightDetails, List<BookingDetails> bookingDetails){
		
		this.repository = repository;
		this.flightDetails = flightDetails;
		this.bookingDetails = bookingDetails;
	}
	public void findAll()
	{
		flightDetails = repository.findAll();
	}
	public List<FlightDetails> findDetails(int sortValue)
	{
		findAll();
		if(sortValue==1)
		{
			Collections.sort(flightDetails, Comparator.comparing(FlightDetails::getPrice));
			return flightDetails;
		}
		else if(sortValue==2)
		{
			Comparator<FlightDetails> sortAirlineName = Comparator.comparing(FlightDetails::getAirlineName);
			Comparator<FlightDetails> sortFlightNumber = Comparator.comparing(FlightDetails::getFlightNumber);
			Comparator<FlightDetails> sortPrice= Comparator.comparing(FlightDetails::getPrice);
			Collections.sort(flightDetails, sortAirlineName.thenComparing(sortFlightNumber).thenComparing(sortPrice));
			return flightDetails;
		}
		else
			return flightDetails;
		
	}
	public List<String> findbyName(String flightNumber)
	{
		List<String > gender_name = new ArrayList<>();
		gender_name.add(flightNumber);
		return gender_name;
	}
	public List<FlightDetails> searchByOptional(String sourceCity, String destinationCity, LocalDate departureDate,LocalDate returnDate) {
		
			java.util.function.Predicate<? super FlightDetails> predicate = user -> user.getSourceCity().equals(sourceCity); 
			if(returnDate!=null)
			{
				predicate =predicate.and(user -> ((FlightDetails) user).getReturnDate().equals(returnDate));
			}
		return flightDetails.stream().filter(predicate)
	    		.filter(user -> user.getDestinationCity().equals(destinationCity))
	            .filter(user -> user.getDepartureDate().equals(departureDate))
	            .collect(Collectors.toList());
	}
}
