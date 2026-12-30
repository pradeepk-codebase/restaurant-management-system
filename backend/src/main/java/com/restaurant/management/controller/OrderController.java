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

import com.restaurant.management.entity.Order;
import com.restaurant.management.service.OrderService;

import jakarta.transaction.Transactional;
import jakarta.validation.Valid;

import java.util.*;

@RestController
public class OrderController {
	
	private final OrderService orderService;
	
	public OrderController(OrderService orderService) {
		this.orderService = orderService;
	}
	
	@PostMapping("/api/orders")
	public Order createOrder( @Valid @RequestBody Order order) {
		
		return orderService.createOrder(order);
	}
	
	
	@GetMapping("/api/orders")
	public List<Order> getAllOrders(){
		return orderService.getAllOrders();
	}
	
	@Transactional
	@GetMapping("/api/orders/{id}")
	public Order getOrderById(@PathVariable long id){
		
		return orderService.getById(id);
	}
	
	@PutMapping("/api/orders/{id}")
	public Order updateOrder(@Valid @RequestBody Order order,@PathVariable long id) {
		
		return orderService.updateOrder(order, id);
	}
	
	@Transactional
	@DeleteMapping("/api/orders/{id}")
	public ResponseEntity<String> deleteOrder(@PathVariable long id){
		
		 orderService.deleteOrder(id);
		
       return ResponseEntity.status(HttpStatus.OK).body("Order Deleted Successfully");
		
	}
	
	


}
