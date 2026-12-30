package com.restaurant.management.service;

import org.springframework.stereotype.Service;
import com.restaurant.management.exception.*;


import com.restaurant.management.entity.Customer;
import com.restaurant.management.repository.*;
import java.util.*;


@Service
public class CustomerService {
	
	private final CustomerRepository customerRepository;
	
	public CustomerService(CustomerRepository customerRepository) {
		this.customerRepository = customerRepository;
	}
	
	public Customer createCustomer(Customer customer) {
		return customerRepository.save(customer);
	}
	
	public List<Customer> getAllCustomer() {
		
		return customerRepository.findAll();
	}
	
	public Customer getCustomerById(long id) {
		
		Customer CustomerId = customerRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Customer Id Not Found"));
		
		return CustomerId;
		
	}
	
	public Customer updateCustomer(Customer customer,long id) {
		
		Customer existing = customerRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Customer Id Not Found"));

		existing.setName(customer.getName());
		
		existing.setPhoneNumber(customer.getPhoneNumber());
		
		existing.setEmail(customer.getEmail());
			
		return customerRepository.save(existing);

	}
	
	public  boolean deleteCustomer (long id) {
		
		Customer existingCustomerId = customerRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Customer Id Not Found"));
		
		customerRepository.deleteById(id);
		
		return true;
	
		
	}
	
	

}
