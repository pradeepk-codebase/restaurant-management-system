package com.restaurant.management.controller;

import org.springframework.web.bind.annotation.PostMapping;

import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;


import com.restaurant.management.entity.OrderItem;
import com.restaurant.management.service.OrderItemService;

import jakarta.transaction.Transactional;
import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import java.util.*;

@RestController
public class OrderItemController {
	
	private final OrderItemService orderItemService;
	
	
	public OrderItemController(OrderItemService orderItemService) {
		this.orderItemService=orderItemService;
	
	}
	
	@PostMapping("/api/orderitems/orders/{orderId}/menuItems/{menuItemId}")
	public OrderItem createOrderItem(
			@Valid @RequestBody OrderItem orderItem, 
			@PathVariable Long orderId, 
			@PathVariable Long menuItemId ) 
	{

		return orderItemService.createOrder(orderItem,orderId,menuItemId);
	}
	
	@Transactional
	@GetMapping("/api/orderitems")
	public List<OrderItem> getAllOrderItems(){
		return orderItemService.getAllOrderItems();
	}
	
	@GetMapping("/api/orderitems/{id}")
	public OrderItem getOrderItemById(@PathVariable long id) {
		
		return orderItemService.getOrderItemById(id);
	}
	
	@PutMapping("/api/orderitems/{id}/orders/{orderId}/menuItems/{menuItemId}")
	public OrderItem updateOrderItem(
			@Valid @RequestBody OrderItem orderItem,
			@PathVariable Long id,
			@PathVariable Long orderId,
			@PathVariable Long menuItemId) {
		
		return orderItemService.updateOrderItem(orderItem, id, orderId, menuItemId);
	}
	
	
	@DeleteMapping("/api/orderitems/{id}")
	public ResponseEntity<String> deleteOrderitem(@PathVariable long id) {
		
		orderItemService.deleteOrderItem(id);
		
		return ResponseEntity.status(HttpStatus.OK).body("Order Item Deleted Successfully");
	
	}

}
