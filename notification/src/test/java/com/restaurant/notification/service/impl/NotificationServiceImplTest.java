package com.restaurant.notification.service.impl;

import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.boot.test.context.SpringBootTest;

import com.restaurant.notification.entity.Customer;
import com.restaurant.notification.entity.Reservation;
import com.restaurant.notification.repository.ReservationRepository;
import com.restaurant.notification.request.NotificationRequest;
import com.restaurant.notification.request.NotificationRequest.NotificationType;

@SpringBootTest
public class NotificationServiceImplTest {

	@InjectMocks
	NotificationServiceImpl notificationServiceImpl;
	@Mock
	ReservationRepository reservationRepository;
	
	private Reservation mockReservation = new Reservation();
	private Customer mockCustomer = new Customer();
	
	@Test
	public void testSendNotification_success1() {
		NotificationRequest reservationRequest = new NotificationRequest();
		reservationRequest.setId(2);
		reservationRequest.setNotificationType(NotificationType.SMS);
		
		mockCustomer.setName("mockName");
		mockCustomer.setEmail("mockEmail");
		mockCustomer.setPhoneNumber("mockPhoneNumber");
		mockReservation.setNotificationType("SMS");
		mockReservation.setCustomer(mockCustomer);
		when(reservationRepository.findById(anyInt())).thenReturn(mockReservation);
		
		notificationServiceImpl.sendNotification(reservationRequest);
	}
	
	@Test
	public void testSendNotification_success2() {
		NotificationRequest reservationRequest = new NotificationRequest();
		reservationRequest.setId(2);
		reservationRequest.setNotificationType(NotificationType.EMAIL);
		
		mockCustomer.setName("mockName");
		mockCustomer.setEmail("mockEmail");
		mockCustomer.setPhoneNumber("mockPhoneNumber");
		mockReservation.setNotificationType("EMAIL");
		mockReservation.setCustomer(mockCustomer);
		when(reservationRepository.findById(anyInt())).thenReturn(mockReservation);
		
		notificationServiceImpl.sendNotification(reservationRequest);
	}
	
	@Test
	public void testSendNotification_failed() {
		NotificationRequest reservationRequest = new NotificationRequest();
		reservationRequest.setId(2);
		
		mockCustomer.setName("mockName");
		mockCustomer.setEmail("mockEmail");
		mockCustomer.setPhoneNumber("mockPhoneNumber");
		mockReservation.setCustomer(mockCustomer);
		when(reservationRepository.findById(anyInt())).thenReturn(mockReservation);
		
		Assertions.assertThrows(NullPointerException.class, () -> notificationServiceImpl.sendNotification(reservationRequest));
		

	}
}
