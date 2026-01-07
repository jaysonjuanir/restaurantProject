package com.restaurant.reservation.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.restaurant.reservation.request.ReservationRequest;
import com.restaurant.reservation.request.ReservationUpdateRequest;
import com.restaurant.reservation.response.ReservationResponse;
import com.restaurant.reservation.service.ReservationService;

@RestController
public class ReservationController {

	@Autowired
	ReservationService reservationService;

	@PostMapping(path = "/reservation/createReservation", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	public @ResponseBody Object createReservation(
			@RequestBody(required = false) ReservationRequest reservationRequest) {
		System.out.println("Create Reservation for Customer " + reservationRequest.getName());

		ReservationResponse response = reservationService.createReservation(reservationRequest);
		return ResponseEntity.status(response.getStatus()).body(response);
	}

	@PatchMapping(path = "/reservation/cancelReservation/{id}")
	public @ResponseBody Object cancelReservation(@PathVariable(required = false) String id) {
		System.out.println("Cancelling Reservation for Reservation ID: " + id);
		ReservationResponse response = reservationService.cancelReservation(id);
		return ResponseEntity.status(response.getStatus()).body(response);
	}

	@GetMapping(path = "/reservation/viewReservations/")
	public @ResponseBody Object viewReservations() {
		System.out.println("Getting the list of all reservations");
		ReservationResponse response = reservationService.viewReservations();
		return ResponseEntity.status(response.getStatus()).body(response);
	}

	@GetMapping(path = "/reservation/viewReservation/{id}")
	public @ResponseBody Object viewReservations(@PathVariable(required = false) String id) {
		System.out.println("Getting the list of the specific reservation ID: " + id);
		ReservationResponse response = reservationService.viewReservation(id);
		return ResponseEntity.status(response.getStatus()).body(response);
	}

	@PatchMapping(path = "/reservation/updateReservation/{id}")
	public @ResponseBody Object updateReservation(@PathVariable(required = false) String id,
			@RequestBody(required = false) ReservationUpdateRequest reservationUpdateRequest) {
		System.out.println("Updating the Reservation for Reservation ID: " + id);
		ReservationResponse response = reservationService.updateReservation(id, reservationUpdateRequest);
		return ResponseEntity.status(response.getStatus()).body(response);
	}
}
