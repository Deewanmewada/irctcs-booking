package com.irctc.repository;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.irctc.entity.BookingEntity;



@Repository
public interface BookingRepository extends JpaRepository<BookingEntity, Long> {
	
	Optional<BookingEntity> findByPnrNumber(String pnrNumber);
	
	Page<BookingEntity> findByUserId(String userId, Pageable pageable);
}	
