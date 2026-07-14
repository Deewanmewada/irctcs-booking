package com.irctc.service;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.irctc.entity.BookingEntity;
import com.irctc.repository.BookingRepository;
import com.irctc.request.BookingRequest;
import com.irctc.response.BookingResponse;
import com.irctc.response.BookingStatusResponse;

@Service
public class BookingService {

	@Autowired
	BookingRepository bookingRepository;

	public static String generatePnr() {
		Random random = new Random();
		long pnr = 1000000000L + (long) (random.nextDouble() * 9000000000L);
		return String.valueOf(pnr);
	}

	public BookingResponse doBooking(BookingRequest request) {

		BookingEntity bookingEntity = new BookingEntity();

		bookingEntity.setFromStation(request.getFromStation());
		bookingEntity.setToStation(request.getToStation());
		bookingEntity.setAge(request.getAge());
		bookingEntity.setGender(request.getGender());
		bookingEntity.setJourneyDate(request.getJourneyDate());
		bookingEntity.setPassengerName(request.getPassengerName());
		bookingEntity.setTravelClass(request.getTravelClass());
		bookingEntity.setUserId(request.getUserId());
		bookingEntity.setPnrNumber(generatePnr());
		bookingEntity.setBookingStatus("CONFIRMED");

		bookingEntity = bookingRepository.save(bookingEntity);

		BookingResponse bookingResponse = new BookingResponse();

		bookingResponse.setBookingStatus(bookingEntity.getBookingStatus());
		bookingResponse.setPnrNumber(bookingEntity.getPnrNumber());
		bookingResponse.setMessage("Ticket booked successfully");
		bookingResponse.setBookingId(bookingEntity.getBookingId());

		return bookingResponse;

	}

	// Return status 

	public BookingStatusResponse getStatus(String pnrNumber) {

		Optional<BookingEntity> optional = bookingRepository.findByPnrNumber(pnrNumber);

		if (optional.isPresent()) {
			BookingEntity entity = optional.get();
			
			BookingStatusResponse response = new BookingStatusResponse();

			response.setPassengerName(entity.getPassengerName());
			response.setBookingStatus(entity.getBookingStatus());
			

			return response;

		}

		return null;
	}
	
	//delete
	public BookingEntity cancelTicket(String pnrNumber) {
		Optional<BookingEntity> optional = bookingRepository.findByPnrNumber(pnrNumber);
		
		if(optional.isPresent()) {
			
			BookingEntity response = optional.get();
			response.setBookingStatus("CANCELLED");
			
			return bookingRepository.save(response);
		}
		return null;
	}
	
	//finaAll
	public List<BookingEntity> findAll(){		
		return  bookingRepository.findAll();
	}
	
	//update 
	public BookingEntity updateBooking(String pnrNumber, BookingRequest request) {
		Optional<BookingEntity> optional = bookingRepository.findByPnrNumber(pnrNumber);
		
		if(optional.isPresent()) {
			BookingEntity entity = optional.get();
			
			 entity.setFromStation(request.getFromStation());
		        entity.setToStation(request.getToStation());
		        entity.setJourneyDate(request.getJourneyDate());
		        entity.setTravelClass(request.getTravelClass());
		        entity.setPassengerName(request.getPassengerName());
		        entity.setAge(request.getAge());
		        entity.setGender(request.getGender());
		       
			
			return bookingRepository.save(entity);
		}
		return null;
	}
	
	//find by user id
	
	public List<BookingResponse> findByUserId(String userId, int pageNumber, int pageSize){
		
		Pageable pageable = PageRequest.of(pageNumber, pageSize);
		
		Page<BookingEntity> page = bookingRepository.findByUserId(userId, pageable);
		
	    List<BookingResponse> responseList = new ArrayList<>();

		
	    for (BookingEntity entity : page.getContent()) {
					
			BookingResponse response = new BookingResponse();
			
			response.setBookingId(entity.getBookingId());
			response.setBookingStatus(entity.getBookingStatus());
			response.setPnrNumber(entity.getPnrNumber());
			
			responseList.add(response);
			
			
		}
		return responseList;
		
	}
}
