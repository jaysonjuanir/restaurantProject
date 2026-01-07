package com.restaurant.reservation.helper;

import java.net.HttpURLConnection;

import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.boot.test.context.SpringBootTest;

import com.restaurant.reservation.request.NotificationRequest;
import com.restaurant.reservation.request.NotificationRequest.NotificationType;

@SpringBootTest
public class NotificationClientHelperTest {

	@InjectMocks
	NotificationClientHelper helper;
	
	@Mock
	HttpURLConnection connection;
	
	@Test
	public void testSendNotification_success() throws Exception {
		NotificationRequest notificationRequest = new NotificationRequest();
		notificationRequest.setId(1);
		notificationRequest.setUrl("http://localhost:8091/notification/sendNotification");
		notificationRequest.setNotificationType(NotificationType.SMS);
		
		helper.sendNotification(notificationRequest);
		
	}

	@Test
	public void testSendNotification_failed() throws Exception {
		NotificationRequest notificationRequest = new NotificationRequest();
		notificationRequest.setId(1);
		notificationRequest.setUrl("http://www.google.com");
		notificationRequest.setNotificationType(NotificationType.SMS);
		
		helper.sendNotification(notificationRequest);
		
	}
}
