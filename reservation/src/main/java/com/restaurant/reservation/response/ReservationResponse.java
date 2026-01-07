package com.restaurant.reservation.response;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.restaurant.reservation.entity.Reservation;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ReservationResponse {

	private Boolean isSuccess;
	private String message;
	private int status;
	private Reservation reservation;
	private List<Reservation> reservationList;

	public ReservationResponse() {
	}

	public ReservationResponse(Boolean isSuccess, String message, int status) {
		super();
		this.isSuccess = isSuccess;
		this.message = message;
		this.status = status;
	}

	public Boolean getIsSuccess() {
		return isSuccess;
	}

	public void setIsSuccess(Boolean isSuccess) {
		this.isSuccess = isSuccess;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}

	public List<Reservation> getReservationList() {
		return reservationList;
	}

	public void setReservationList(List<Reservation> reservationList) {
		this.reservationList = reservationList;
	}

	public Reservation getReservation() {
		return reservation;
	}

	public void setReservation(Reservation reservation) {
		this.reservation = reservation;
	}

}
