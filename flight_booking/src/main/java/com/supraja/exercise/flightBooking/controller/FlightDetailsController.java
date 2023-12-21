package com.supraja.exercise.flightBooking.controller;


import com.supraja.exercise.flightBooking.jpa.BookingDetailsRepository;
import com.supraja.exercise.flightBooking.model.BookingDetails;
import com.supraja.exercise.flightBooking.model.FlightDetails;
import com.supraja.exercise.flightBooking.service.FlightBookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;


@RestController
public class FlightDetailsController {
	

	private FlightBookingService service;
	private BookingDetailsRepository bookingRepository;
	@Autowired
	public FlightDetailsController(FlightBookingService service, BookingDetailsRepository bookingRepository){
			this.service=service;
			this.bookingRepository=bookingRepository;
		}
		@GetMapping("/flight-details")
		public List<FlightDetails> retrieveAllUsers()
		{
			return service.findDetails(0);
		}
		@GetMapping("/flight-details/id")
		public List<FlightDetails> getOptionalDetails(@RequestParam(value = "sourceCity") String sourceCity,
				@RequestParam(value = "destinationCity") String destinationCity,
				@RequestParam(value = "departureDate")LocalDate departureDate, @RequestParam
				(value = "returnDate", required = false)LocalDate returnDate)
		{
			return service.searchByOptional(sourceCity,destinationCity,departureDate,returnDate);
		}
		
		@GetMapping("/flight-details/prices")
		public List<FlightDetails> sortPrice()
		{
			return service.findDetails(1);
		}
		@GetMapping("/flight-details/details")
		public Iterable<FlightDetails> sortData()
		{
			return service.findDetails(2);
		}
		@PostMapping("booking-details")
		public String createData(@RequestBody BookingDetails bookingDetails)
		{
		 bookingRepository.save(bookingDetails);
		 return "Booking Id: "+bookingDetails.getBookingId()+"\nYour Booking is Successful";
		}
//		@GetMapping("booking-details/details")
//		public List<BookingDetails> retrieveAllData()
//		{
//			return bookingRepository.findAll();
//		}
//		@GetMapping("booking-details/details/{bookingId}")
//		public Optional<BookingDetails> retrieveData(@PathVariable int bookingId)
//		{
//			return bookingRepository.findById(bookingId);
//		}
	@GetMapping("booking-details/details")
	public String retrieveData(@RequestBody BookingDetails bookingDetails)
	{
		String data = "Supraja";
		return data;
	}
		@DeleteMapping("/booking-details/details/{bookingId}")
		public String deleteData(@PathVariable int bookingId)
		{
			if(bookingRepository.findById(bookingId) != null)
			{
				bookingRepository.deleteById(bookingId);
				return "Booking Details deleted Succesfully";
			}
			else if(bookingRepository.findById(bookingId) == null)
				return "No records found with the given data";
			return null;
				
		}
}
