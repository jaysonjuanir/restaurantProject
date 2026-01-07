package com.restaurant.notification.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.restaurant.notification.entity.Reservation;
import com.restaurant.notification.repository.ReservationRepository;
import com.restaurant.notification.request.NotificationRequest;
import com.restaurant.notification.request.NotificationRequest.NotificationType;
import com.restaurant.notification.response.NotificationResponse;
import com.restaurant.notification.service.NotificationService;

@Service
public class NotificationServiceImpl implements NotificationService {

	@Autowired
	ReservationRepository reservationRepository;

	@Override
	public NotificationResponse sendNotification(NotificationRequest reservationRequest) {
		System.out.println("Reservation ID: " + reservationRequest.getId());
		Reservation reservation = reservationRepository.findById(reservationRequest.getId());

		NotificationType type = NotificationType.valueOf(reservation.getNotificationType());

		if (reservationRequest.getNotificationType() != null) {
			type = reservationRequest.getNotificationType();
		}

		String message = "";
		if (type.equals(NotificationType.SMS)) {
			System.out.println("Sent SMS!");
			message = "Notification Successfully Sent to " + reservation.getCustomer().getPhoneNumber() + " via SMS!";
		} else if (type.equals(NotificationType.EMAIL)) {
			System.out.println("Sent EMAIL!");
			message = "Notification Successfully Sent to " + reservation.getCustomer().getEmail() + " via EMAIL!";
		}

		return new NotificationResponse(true, message, 200);
	}

}
