package com.restaurant.management.entity;

import jakarta.persistence.*;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

import java.time.*;

import org.hibernate.annotations.CreationTimestamp;

@Entity
@Table(name = "table_reservation")
public class TableReservation {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	
	@Min(value = 1)
	@Column(name ="table_number", nullable=false)
	private int tableNumber;
	
	@NotNull
	@Future(message = "Event date must be in the future")
	@Column(name = "reservation_time", nullable= false)
	private LocalDateTime reservationTime;
	
	@CreationTimestamp
	@Column(name="booking_created", nullable=false)
	private LocalDateTime createdAt;
	
	@Min(value = 1,message ="Minimum one Guest")
	@Column(name = "number_of_guest", nullable=false)
	private int numberOfGuest;
	
	@ManyToOne
	@JoinColumn(name ="customer_id",nullable=false)
	private Customer customer;

	public TableReservation() {
		super();
		// TODO Auto-generated constructor stub
	}

	public TableReservation( 
			 int tableNumber,
		     LocalDateTime reservationTime,
			 int numberOfGuest,
			 Customer customer) {
		super();
		this.tableNumber = tableNumber;
		this.reservationTime = reservationTime;
	
		this.numberOfGuest = numberOfGuest;
		this.customer = customer;
	}

	public long getId() {
		return id;
	}



	public int getTableNumber() {
		return tableNumber;
	}

	public void setTableNumber(int tableNumber) {
		this.tableNumber = tableNumber;
	}

	public LocalDateTime getReservationTime() {
		return reservationTime;
	}

	public void setReservationTime(LocalDateTime reservationTime) {
		this.reservationTime = reservationTime;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}


	public int getNumberOfGuest() {
		return numberOfGuest;
	}

	public void setNumberOfGuest(int numberOfGuest) {
		this.numberOfGuest = numberOfGuest;
	}

	public Customer getCustomer() {
		return customer;
	}

	public void setCustomer(Customer customer) {
		this.customer = customer;
	}
	
	

}
