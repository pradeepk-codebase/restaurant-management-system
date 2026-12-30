package com.restaurant.management.service;

import org.springframework.stereotype.Service;


import com.restaurant.management.exception.ResourceNotFoundException;
import com.restaurant.management.entity.Customer;
import com.restaurant.management.entity.Order;
import com.restaurant.management.entity.OrderItem;
import com.restaurant.management.repository.CustomerRepository;
import com.restaurant.management.repository.OrderItemRepository;
import com.restaurant.management.repository.OrderRepository;

import java.math.BigDecimal;
import java.util.*;

@Service
public class OrderService {
	
	private final OrderRepository orderRepository;
	private final CustomerRepository customerRepository;
	private final OrderItemRepository orderItemRepository;
	
	public OrderService(OrderRepository orderRepository, CustomerRepository customerRepository, OrderItemRepository orderItemRepository) {
		this.orderRepository = orderRepository;
		this.customerRepository = customerRepository;
		this.orderItemRepository = orderItemRepository ;
	}
	
	public Order createOrder(Order order) {
		
		long customerId = order.getCustomer().getId();
		Customer existingCustomerId = customerRepository.findById(customerId).orElseThrow(() -> new ResourceNotFoundException("Customer Id Not Found"));
		
	      order.setCustomer(existingCustomerId);
	      
	      order.setTotalBill(BigDecimal.ZERO);
				
		return orderRepository.save(order);
	}
	
	public List<Order> getAllOrders() {
		
		return orderRepository.findAll();
	}
	
	public Order getById(long id){
		
		Order orderId = orderRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Order Id Not Found"));
		
		return orderId;
	}
	
	
	public Order updateOrder(Order order, long id) {
		
		Order existing = orderRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Order Id Not Found"));
	    
		existing.setStatus(order.getStatus());
			
			return orderRepository.save(existing);

	}
	
	
	public boolean deleteOrder(long id) {
		
		
		
		Order existingOrder = orderRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Order Id Not Found"));
		
		
		List<OrderItem> existingOrderItems = orderItemRepository.findByOrder_Id(id);
		
		orderItemRepository.deleteAll(existingOrderItems);
		
		orderRepository.deleteById(id);
			
		return true;
			

	}

}
