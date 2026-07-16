
package com.irctc.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.irctc.entity.BookingEntity;
import com.irctc.request.BookingRequest;
import com.irctc.response.BookingResponse;
import com.irctc.response.BookingStatusResponse;
import com.irctc.service.BookingService;

@RestController
@RequestMapping("/irctc/booking/")
public class BookingController {
	
	@Autowired
	BookingService bookingService;
	
//	@PostMapping("confirmticket")
//	public BookingResponse doBooking(@RequestBody BookingRequest request) {
//		return bookingService.doBooking(request);
//		
//		
//	}
	
	//get by pnr
	@GetMapping("/status/{pnrNumber}")
	public BookingStatusResponse getStatus(@PathVariable String pnrNumber) {
		return bookingService.getStatus(pnrNumber);
		
	}
	
	//delete by pnr number
	@PutMapping("cancel/{pnrNumber}")
	public BookingEntity cancelTicket(@PathVariable("pnrNumber") String pnrNumber) {
		
		return bookingService.cancelTicket(pnrNumber);
	}
	
	//getAll
	@GetMapping("findAll")
	public List<BookingEntity> findAll(){
		return bookingService.findAll();
	}
	
	@PutMapping("update/{pnrNumber}")
	public BookingEntity updateBooking(@PathVariable("pnrNumber") String pnrNumber , @RequestBody BookingRequest request) {
		
		return bookingService.updateBooking(pnrNumber, request);
	}
	
	//findBY userId
	@GetMapping("findbyuserid/{userId}")
	public List<BookingResponse> findByUserId(@PathVariable("userId") String userId,@RequestParam int pageNumber, @RequestParam int pageSize ){
		
		return bookingService.findByUserId(userId, pageNumber, pageSize);
	}
	
	
	
}
