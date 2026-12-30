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

import com.restaurant.management.entity.Customer;
import com.restaurant.management.service.*;

import jakarta.validation.Valid;

import java.util.*;

@RestController
public class CustomerController {

	private final CustomerService customerService;
	
	public CustomerController(CustomerService customerService) {
		this.customerService = customerService;
	}
	
	@PostMapping("/api/customers")
	public Customer cretaeCustomer(@Valid @RequestBody Customer customer) {
		
		return customerService.createCustomer(customer);
		
		
	}
	
	@GetMapping("/api/customers")
	public List<Customer> getAllcustomer(){
		return customerService.getAllCustomer();
	}
	
	@GetMapping("/api/customers/{id}")
	public Customer getCustomerById(@PathVariable long id) {
		
		return customerService.getCustomerById(id);
	}
	@PutMapping("/api/customers/{id}")
	public Customer UpdateCustomer(@Valid @RequestBody Customer customer, @PathVariable long id) {
		
		return customerService.updateCustomer(customer, id);
	}
	
	@DeleteMapping("/api/customers/{id}")
	public ResponseEntity<String> deleteCustomer(@PathVariable long id) {
		
		 customerService.deleteCustomer(id);
		
		return ResponseEntity.status(HttpStatus.OK).body("Customer Deleted Successfully");
	}
}
