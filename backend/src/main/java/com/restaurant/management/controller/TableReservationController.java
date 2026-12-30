package com.restaurant.management.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.restaurant.management.entity.TableReservation;
import java.util.*;
import com.restaurant.management.service.TableReservationService;

import jakarta.validation.Valid;

@RestController
public class TableReservationController {
	
	private final TableReservationService tableReservationService;
       
	
	public TableReservationController(TableReservationService tableReservationService) {
		this.tableReservationService =tableReservationService;
	}
	
	@PostMapping("/api/tablereservations/customer/{customerId}")
	public TableReservation createReservation(@Valid @RequestBody TableReservation tableReservation,@PathVariable long customerId) {
		
		return tableReservationService.createReservation(tableReservation, customerId);
	}
	
	@GetMapping("/api/tablereservations")
	public List<TableReservation> getAllReservations(){
		
		return tableReservationService.getAllReservation();
		
	}
	
	@GetMapping("/api/tablereservations/{id}")
	public TableReservation getReservationById(@PathVariable long id){
		return tableReservationService.getReservationById(id);
	}
	
	@PutMapping("/api/tablereservations/{id}/customer/{customerId}")
	public TableReservation updateReservation(
			@Valid @RequestBody TableReservation tableReservation,
			@PathVariable long id, 
			@PathVariable long customerId) {
		
		return tableReservationService.updateReservation(tableReservation, id, customerId);
	}
	
	@DeleteMapping("/api/tablereservations/{id}")
	public ResponseEntity<String> deleteReservation(@PathVariable long id){
		
		 tableReservationService.deletereservation(id);
		 
		 return ResponseEntity.status(HttpStatus.OK).body("Table Reservation Deleted Successfully");
		
	
		
	}
}
