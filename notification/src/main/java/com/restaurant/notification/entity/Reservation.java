package com.restaurant.notification.entity;

import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "reservation")
public class Reservation {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(insertable = false, updatable = false)
	private int id;
	@Embedded
	private Customer customer;
	@Column(name = "date", nullable = false, length = 255)
	private Date reservationDate;
	@Column(name = "numberOfGuest", nullable = false, length = 255)
	private int numberOfGuest;
	@Column(name = "notificationType", nullable = false, length = 255)
	private String notificationType;
	@Column(name = "isReserved")
	private boolean isReserved;
	@Column(name = "isSentReminder")
	private boolean isSentReminder;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public Customer getCustomer() {
		return customer;
	}

	public void setCustomer(Customer customer) {
		this.customer = customer;
	}

	public Date getReservationDate() {
		return reservationDate;
	}

	public void setReservationDate(Date reservationDate) {
		this.reservationDate = reservationDate;
	}

	public int getNumberOfGuest() {
		return numberOfGuest;
	}

	public void setNumberOfGuest(int numberOfGuest) {
		this.numberOfGuest = numberOfGuest;
	}

	public String getNotificationType() {
		return notificationType;
	}

	public void setNotificationType(String notificationType) {
		this.notificationType = notificationType;
	}

	public boolean isReserved() {
		return isReserved;
	}

	public void setReserved(boolean isReserved) {
		this.isReserved = isReserved;
	}

	public boolean isSentReminder() {
		return isSentReminder;
	}

	public void setSentReminder(boolean isSentReminder) {
		this.isSentReminder = isSentReminder;
	}

}
