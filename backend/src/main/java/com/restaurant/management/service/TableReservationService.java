package com.restaurant.management.service;

import org.springframework.stereotype.Service;


import com.restaurant.management.entity.Customer;
import com.restaurant.management.entity.TableReservation;
import com.restaurant.management.exception.ResourceNotFoundException;
import com.restaurant.management.repository.CustomerRepository;
import com.restaurant.management.repository.TableReservationRepository;
import java.util.*;

@Service
public class TableReservationService {
	
	private final TableReservationRepository tableReservationRepository;
	private final CustomerRepository customerRepository;
	
	public TableReservationService(TableReservationRepository tableReservationRepository,CustomerRepository customerRepository) {
		this.tableReservationRepository=tableReservationRepository;
		this.customerRepository =customerRepository;
	}
	
	public TableReservation createReservation(TableReservation tableReservation,long customerId) {
		
		Customer existingCustomer = customerRepository.findById(customerId).orElseThrow(() -> new ResourceNotFoundException("Customer Id Not Found"));

	    tableReservation.setCustomer(existingCustomer);
	    
		return tableReservationRepository.save(tableReservation);
		
		
				
	}
	
	public List<TableReservation> getAllReservation(){
		
		return tableReservationRepository.findAll();
	}
	
	public TableReservation getReservationById(long id){
		
		TableReservation tableReservationId = tableReservationRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Table Reservation Id Not Found"));
		
		return tableReservationId;
	}
	
	public TableReservation updateReservation(TableReservation tableReservation,long id, long customerId) {
		
		TableReservation existingTableReservation = tableReservationRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Table Reservation Id Not Found"));
		
		Customer existingCustomer = customerRepository.findById(customerId).orElseThrow(() -> new ResourceNotFoundException("Customer Id Not Found"));
		
	
			
			existingTableReservation.setTableNumber(tableReservation.getTableNumber());
			
			existingTableReservation.setReservationTime(tableReservation.getReservationTime());
			
			existingTableReservation.setNumberOfGuest(tableReservation.getNumberOfGuest());
			
			existingTableReservation.setCustomer(existingCustomer);
			
			return tableReservationRepository.save(existingTableReservation);

	}
	
	public boolean deletereservation(long id) {
		
		TableReservation tableReservationId = tableReservationRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Table Reservation Id Not Found"));
		
		tableReservationRepository.deleteById(id);
		
		return true;
		
	}

}
