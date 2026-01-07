package com.restaurant.notification.service;

import org.springframework.stereotype.Service;

import com.restaurant.notification.request.NotificationRequest;
import com.restaurant.notification.response.NotificationResponse;

@Service
public interface NotificationService {

	public NotificationResponse sendNotification(NotificationRequest reservationRequest);
}
