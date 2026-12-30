package com.restaurant.management.entity;

import jakarta.validation.constraints.Min;

import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

import jakarta.persistence.*;

@Entity
public class OrderItem {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private long id;
	
	@NotNull(message = "Quantity is required")
	@Min(value = 1, message = "Quantity must be at least 1")
	@Column(name = "foodItem_quantity", nullable = false)
	private Integer quantity;
	
	@ManyToOne
	@JoinColumn(name ="order_id"  , nullable = false)
	private Order order;
	
	@ManyToOne
	@JoinColumn(name ="menuItem_id", nullable = false)
	private MenuItem menuItem;
	
	
	@Column(name = "total_amount", precision=10,scale=2)
	private BigDecimal subtotal;





	public OrderItem() {
		super();
		// TODO Auto-generated constructor stub
	}


	public OrderItem(Integer quantity,Order order, MenuItem menuItem) {
		super();
		this.quantity = quantity;
		this.order = order;
		this.menuItem = menuItem;
	
	}


	public long getId() {
		return id;
	}



	public Integer getQuantity() {
		return quantity;
	}


	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}


	public Order getOrder() {
		return order;
	}


	public void setOrder(Order order) {
		this.order = order;
	}


	public MenuItem getMenuItem() {
		return menuItem;
	}


	public void setMenuItem(MenuItem menuItem) {
		this.menuItem = menuItem;
	}


	public BigDecimal getSubtotal() {
		return subtotal;
	}
	
	public void setSubtotal(BigDecimal subtotal) {
	    this.subtotal = subtotal;
	}


	
	
	
	
	

}
