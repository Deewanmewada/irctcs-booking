package com.irctc.request;

import java.time.LocalDate;

public class BookingRequest {
	
		private String fromStation;
		
	    private String toStation;
	    private LocalDate journeyDate;
	    private String travelClass;
	    private String passengerName;
	    private Integer age;
	    private String gender;
	    private String userId;
		
		public String getUserId() {
			return userId;
		}

		public void setUserId(String userId) {
			this.userId = userId;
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
	    
	    
	    
	    
	    
}
