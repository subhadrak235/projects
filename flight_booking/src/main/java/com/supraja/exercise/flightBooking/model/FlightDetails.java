package com.supraja.exercise.flightBooking.model;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import jakarta.persistence.Entity;

import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;


@Entity
@Table
public class FlightDetails {
	private String sourceCity;
	private String destinationCity;
	private LocalDate departureDate;
	private LocalDate returnDate;
	@Id
	private String flightNumber;
	private String airlineName;
	private Integer no_of_stops;
	private Double price;
	private LocalTime arrivalTime;
	private LocalTime departureTime;
	
	
	@OneToMany(mappedBy = "flightDetails")
	private List<BookingDetails> bookingDetails;
	protected FlightDetails() {
		super();
	}
	
	public FlightDetails(String sourceCity, String destinationCity, LocalDate departureDate, LocalDate returnDate,
			String flightNumber, String airlineName, Integer no_of_stops, Double price, LocalTime arrivalTime,
			Integer bookingId, LocalTime departureTime) {
		super();
		this.sourceCity = sourceCity;
		this.destinationCity = destinationCity;
		this.departureDate = departureDate;
		this.returnDate = returnDate;
		this.flightNumber = flightNumber;
		this.airlineName = airlineName;
		this.no_of_stops = no_of_stops;
		this.price = price;
		this.arrivalTime = arrivalTime;
		this.departureTime = departureTime;
	}
	public String getSourceCity() {
		return sourceCity;
	}
	public void setSourceCity(String sourceCity) {
		this.sourceCity = sourceCity;
	}
	public String getDestinationCity() {
		return destinationCity;
	}
	public void setDestinationCity(String destinationCity) {
		this.destinationCity = destinationCity;
	}
	public LocalDate getDepartureDate() {
		return departureDate;
	}
	public void setDepartureDate(LocalDate departureDate) {
		this.departureDate = departureDate;
	}
	public LocalDate getReturnDate() {
		return returnDate;
	}
	public void setReturnDate(LocalDate returnDate) {
		this.returnDate = returnDate;
	}
	public String getFlightNumber() {
		return flightNumber;
	}
	public void setFlightNumber(String flightNumber) {
		this.flightNumber = flightNumber;
	}
	public String getAirlineName() {
		return airlineName;
	}
	public void setAirlineName(String airlineName) {
		this.airlineName = airlineName;
	}
	public Integer getNo_of_stops() {
		return no_of_stops;
	}
	public void setNo_of_stops(Integer no_of_stops) {
		this.no_of_stops = no_of_stops;
	}
	public Double getPrice() {
		return price;
	}
	public void setPrice(Double price) {
		this.price = price;
	}
	public LocalTime getArrivalTime() {
		return arrivalTime;
	}
	public void setArrivalTime(LocalTime arrivalTime) {
		this.arrivalTime = arrivalTime;
	}	
	public LocalTime getDepartureTime() {
		return departureTime;
	}
	public void setDepartureTime(LocalTime departureTime) {
		this.departureTime = departureTime;
	}

	@Override
	public String toString() {
		return "FlightDetails [sourceCity=" + sourceCity + ", destinationCity=" + destinationCity + ", departureDate="
				+ departureDate + ", returnDate=" + returnDate + ", flightNumber=" + flightNumber + ", airlineName="
				+ airlineName + ", no_of_stops=" + no_of_stops + ", price=" + price + ", arrivalTime=" + arrivalTime
					+ ", departureTime=" + departureTime + "]";
	}
	
}
