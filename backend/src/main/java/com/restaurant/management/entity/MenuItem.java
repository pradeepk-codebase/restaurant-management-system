package com.restaurant.management.entity;

import java.math.BigDecimal;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
public class MenuItem {
	
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private long id;
	
	@NotBlank(message = "Food Name is Required")
	@Column(name = "food_name" , nullable= false)
	private String name;
	
	@NotBlank(message = "Food Description is Required")
	@Column(name = "food_description",  nullable= false)
	private String description ;
	
	@NotNull(message = "Price is required")
	@DecimalMin(value = "0.01", message = "Price must be at least 0.01")
	@Column(name = "food_price", nullable= false)
	private BigDecimal price;
	

	@Column(name = "food_available_check")
	private boolean isAvailable;
	
	public MenuItem() {
		super();
		// TODO Auto-generated constructor stub
	}

	public MenuItem(String name, String description, BigDecimal price, boolean isAvailable) {
		super();
		this.name = name;
		this.description = description;
		this.price = price;
		this.isAvailable = isAvailable;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public BigDecimal getPrice() {
		return price;
	}

	public void setPrice(BigDecimal price) {
		this.price = price;
	}

	public boolean isAvailable() {
		return isAvailable;
	}

	public void setAvailable(boolean isAvailable) {
		this.isAvailable = isAvailable;
	}
	
	

}
