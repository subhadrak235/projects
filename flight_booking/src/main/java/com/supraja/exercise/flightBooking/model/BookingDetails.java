package com.supraja.exercise.flightBooking.model;


import jakarta.persistence.Entity;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
@Entity
public class BookingDetails {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long bookingId;
	private Integer no_of_seats;
	private Double totalPrice;
	private String gender;
	@ManyToOne
	@JoinColumn(name = "flightNumber")
	private FlightDetails flightDetails;
	private String customerName;
	public BookingDetails() {
		super();
	}
	public long getBookingId() {
		return bookingId;
	}
	public void setBookingId(Long bookingId) {
		this.bookingId = bookingId;
	}
	public String getCustomerName() {
		return customerName;
	}
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}
	public Integer getNo_of_seats() {
		return no_of_seats;
	}
	public void setNo_of_seats(Integer no_of_seats) {
		this.no_of_seats = no_of_seats;
	}
	public Double getTotalPrice() {
		return totalPrice;
	}
	public void setTotalPrice(Double totalPrice) {
		this.totalPrice = totalPrice;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	
	
	public FlightDetails getFlightDetails() {
		return flightDetails;
	}
	public void setFlightDetails(FlightDetails flightDetails) {
		this.flightDetails = flightDetails;
	}
//	public BookingDetails(Long bookingId, Integer no_of_seats, Double totalPrice, String gender,
//			FlightDetails flightDetails, String customerName) {
//		super();
//		this.bookingId = bookingId;
//		this.no_of_seats = no_of_seats;
//		this.totalPrice = totalPrice;
//		this.gender = gender;
//		this.flightDetails = flightDetails;
//		this.customerName = customerName;
//	}
	public BookingDetails( Integer no_of_seats, Double totalPrice, String gender,
						  String customerName) {

		this.no_of_seats = no_of_seats;
		this.totalPrice = totalPrice;
		this.gender = gender;
		this.customerName = customerName;
	}
	@Override
	public String toString() {
		return "BookingDetails [bookingId=" + bookingId + ", no_of_seats=" + no_of_seats + ", totalPrice=" + totalPrice
				+ ", gender=" + gender + ", flightDetails=" + flightDetails + ", customerName=" + customerName + "]";
	}
	
	
}
