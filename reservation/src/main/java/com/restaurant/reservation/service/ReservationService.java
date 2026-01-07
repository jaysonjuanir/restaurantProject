package com.restaurant.reservation.service;

import org.springframework.stereotype.Service;

import com.restaurant.reservation.request.ReservationRequest;
import com.restaurant.reservation.request.ReservationUpdateRequest;
import com.restaurant.reservation.response.ReservationResponse;

@Service
public interface ReservationService {

	public ReservationResponse createReservation(ReservationRequest reservationRequest);

	public ReservationResponse cancelReservation(String reservationId);

	public ReservationResponse viewReservations();

	public ReservationResponse viewReservation(String id);

	public ReservationResponse updateReservation(String id, ReservationUpdateRequest reservationUpdateRequest);
}
