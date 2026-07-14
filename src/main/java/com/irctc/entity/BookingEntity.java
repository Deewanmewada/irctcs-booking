package com.irctc.entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "train_booking")
public class BookingEntity {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long bookingId;

	private String fromStation;

	private String toStation;

	private LocalDate journeyDate;

	private String travelClass;
	
	private String passengerName;

	private Integer age;

	private String gender;
	
	private String pnrNumber;
	
	private String bookingStatus;  // CONFIRMED, RAC, WAITING
	
	private String userId;
	
	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}


	

	 public Long getBookingId() {
		 return bookingId;
	 }

	 public void setBookingId(Long bookingId) {
		 this.bookingId = bookingId;
	 }

	 public String getFromStation() {
		 return fromStation;
	 }

	 public void setFromStation(String fromStation) {
		 this.fromStation = fromStation;
	 }

	 public String getToStation() {
		 return toStation;
	 }

	 public void setToStation(String toStation) {
		 this.toStation = toStation;
	 }

	 public LocalDate getJourneyDate() {
		 return journeyDate;
	 }

	 public void setJourneyDate(LocalDate journeyDate) {
		 this.journeyDate = journeyDate;
	 }

	 public String getTravelClass() {
		 return travelClass;
	 }

	 public void setTravelClass(String travelClass) {
		 this.travelClass = travelClass;
	 }

	 public String getPassengerName() {
		 return passengerName;
	 }

	 public void setPassengerName(String passengerName) {
		 this.passengerName = passengerName;
	 }

	 public Integer getAge() {
		 return age;
	 }

	 public void setAge(Integer age) {
		 this.age = age;
	 }

	 public String getGender() {
		 return gender;
	 }

	 public void setGender(String gender) {
		 this.gender = gender;
	 }

	 public String getPnrNumber() {
		 return pnrNumber;
	 }

	 public void setPnrNumber(String pnrNumber) {
		 this.pnrNumber = pnrNumber;
	 }

	 public String getBookingStatus() {
		 return bookingStatus;
	 }

	 public void setBookingStatus(String bookingStatus) {
		 this.bookingStatus = bookingStatus;
	 }
	 
	 

}
