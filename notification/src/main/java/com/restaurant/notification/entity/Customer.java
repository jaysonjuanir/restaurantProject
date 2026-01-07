package com.restaurant.notification.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public class Customer {
	@Column(name = "name", nullable = false, length = 255)
	private String name;
	@Column(name = "phoneNumber", nullable = false, length = 255)
	private String phoneNumber;
	@Column(name = "email", nullable = false, length = 255)
	private String email;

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
