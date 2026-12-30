package com.restaurant.management.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
public class Customer {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private long id;
	
	@NotBlank(message ="Name is Required")
	@Column(name ="customer_name", nullable = false)
	private String name;
	
	@NotBlank(message ="Phone Number is Required")
	@Column(name = "phone_number", unique = true, nullable = false)
	private String phoneNumber;
	
	@NotBlank(message ="Email is Required")
	@Email(message = "Email should be valid")
	@Column(name = "email", unique = true, nullable = false)
	private String email;


	

	public Customer() {
		super();
		// TODO Auto-generated constructor stub
	}



	public Customer( String name,String phoneNumber, String email) {
		super();
		this.name = name;
		this.phoneNumber = phoneNumber;
		this.email = email;
	}



	public long getId() {
		return id;
	}



	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getPhoneNumber() {
		return phoneNumber;
	}

	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}
	

}
