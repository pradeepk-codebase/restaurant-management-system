package com.restaurant.management.service;

import java.math.BigDecimal;



import org.springframework.stereotype.Service;

import com.restaurant.management.entity.MenuItem;
import com.restaurant.management.entity.Order;
import com.restaurant.management.entity.OrderItem;
import com.restaurant.management.exception.ResourceNotFoundException;
import com.restaurant.management.repository.OrderItemRepository;
import com.restaurant.management.repository.OrderRepository;
import com.restaurant.management.repository.MenuItemRepository;
import java.util.*;

@Service
public class OrderItemService {
	
	private final OrderItemRepository orderItemRepository;
	
	private final MenuItemRepository menuItemRepository ;
	private final OrderRepository orderRepository;
	
	public OrderItemService(OrderItemRepository orderItemRepository,MenuItemRepository menuItemRepository,OrderRepository orderRepository) {
		this.orderItemRepository = orderItemRepository;
		this.menuItemRepository = menuItemRepository;
		this.orderRepository =orderRepository;
	}
	
	
	private void updateOrderTotal(long orderId) {

	    Order existingOrder = orderRepository.findById(orderId).orElseThrow(() -> new ResourceNotFoundException("Order not found"));
  	
	    BigDecimal total = BigDecimal.ZERO;
	    	 
	    List<OrderItem> orderItems = orderItemRepository.findByOrder_Id(orderId);
	    	
	    	for(OrderItem item: orderItems) {
	    		
	    		total = total.add(item.getSubtotal());
	    		 
	    	}
	    existingOrder.setTotalBill(total);
	    	
	    orderRepository.save(existingOrder);

	}
	
	
	public OrderItem createOrder(OrderItem orderItem,Long order_id ,Long menuItem_id ) {
		
		Order order = orderRepository.findById(order_id).orElseThrow(() -> new ResourceNotFoundException("Order not found"));
		
		MenuItem menuItem = menuItemRepository.findById(menuItem_id).orElseThrow(() -> new ResourceNotFoundException("Menuitem not found"));
		
		
		
			orderItem.setOrder(order);
			orderItem.setMenuItem(menuItem);
			
			orderItem.setSubtotal(menuItem.getPrice().multiply(BigDecimal.valueOf(orderItem.getQuantity())));
			
			OrderItem savedOrderItem = orderItemRepository.save(orderItem);
			
			updateOrderTotal( order_id);
			
			return savedOrderItem;
		
			
	}
	
	public List<OrderItem> getAllOrderItems(){
		
		 return orderItemRepository.findAll();
		
	}
	
	public OrderItem getOrderItemById(long id){
		
		OrderItem existingOrderItem = orderItemRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("OrderItem not found"));
		
		return existingOrderItem;
	}

	public OrderItem updateOrderItem( OrderItem orderItem ,long id, long orderId,long menuItemId) {
		
		OrderItem existingOrderItem = orderItemRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("OrderItem not found"));
		Order existingOrder = orderRepository.findById(orderId).orElseThrow(() -> new ResourceNotFoundException("Order not found"));
		MenuItem existingMenuItem = menuItemRepository.findById(menuItemId).orElseThrow(() -> new ResourceNotFoundException("MenuItem not found"));

			long oldOrderId = existingOrderItem.getOrder().getId();
			
			existingOrderItem.setOrder(existingOrder);
			existingOrderItem.setMenuItem(existingMenuItem);	
			existingOrderItem.setQuantity(orderItem.getQuantity());
			existingOrderItem.setSubtotal(existingMenuItem.getPrice().multiply(
					BigDecimal.valueOf(orderItem.getQuantity())
					));
			
			OrderItem saveOrderItem =   orderItemRepository.save(existingOrderItem);
			
			if(oldOrderId != orderId) {
				
				updateOrderTotal(oldOrderId);
		
			}
			
			updateOrderTotal(orderId);
			
			return saveOrderItem ;

	}
	
	
	public boolean  deleteOrderItem(long id){
		OrderItem existingOrderItem = orderItemRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("OrderItem not found"));
	 
			 long orderId =existingOrderItem.getOrder().getId(); 
			 
			 orderItemRepository.deleteById(id);
				
			 updateOrderTotal(orderId);
			 
			return true;

	}
	
	

	
	
	

}
