package com.restaurant.notification.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.restaurant.notification.request.NotificationRequest;
import com.restaurant.notification.response.NotificationResponse;
import com.restaurant.notification.service.NotificationService;

@RestController
public class NotificationController {

	@Autowired
	NotificationService notificationService;

	@PostMapping(path = "notification/sendNotification", 
			consumes = MediaType.APPLICATION_JSON_VALUE, 
			produces = MediaType.APPLICATION_JSON_VALUE)
	public @ResponseBody Object sendNotification(
			@RequestBody(required = false) NotificationRequest notificationRequest) {
		System.out.println("Send Notification for Reservation ID: " + notificationRequest.getId());

		NotificationResponse response = notificationService.sendNotification(notificationRequest);
		
		
		return ResponseEntity.status(response.getStatus()).body(response);
	}
}
