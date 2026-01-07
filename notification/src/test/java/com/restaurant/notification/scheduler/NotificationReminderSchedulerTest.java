package com.restaurant.notification.scheduler;

import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.boot.test.context.SpringBootTest;

import com.restaurant.notification.entity.Customer;
import com.restaurant.notification.entity.Reservation;
import com.restaurant.notification.repository.ReservationRepository;

@SpringBootTest
public class NotificationReminderSchedulerTest {

	@InjectMocks
	NotificationReminderScheduler notificationReminderScheduler;
	@Mock
	ReservationRepository reservationRepository;
	
	List<Reservation> mockReservationList = new ArrayList<Reservation>();
	
	@Test
	public void testCheckReservationDateAndSendReminders() {
		Date dateNow = new Date();
		Calendar cal = Calendar.getInstance();
		cal.setTime(dateNow);
		cal.add(Calendar.HOUR, 3);
		Customer mockCustomer = new Customer();
		mockCustomer.setName("testName");
		mockCustomer.setEmail("test@email.com");
		mockCustomer.setPhoneNumber("testPhone");
		Reservation reservation1 = new Reservation();
		reservation1.setReservationDate(cal.getTime());
		reservation1.setSentReminder(false);
		reservation1.setReserved(true);
		reservation1.setNotificationType("SMS");
		reservation1.setCustomer(mockCustomer);
		Reservation reservation2 = new Reservation();
		reservation2.setReservationDate(cal.getTime());
		reservation2.setSentReminder(false);
		reservation2.setReserved(true);
		reservation2.setNotificationType("SMS");
		reservation2.setCustomer(mockCustomer);
		Reservation reservation3 = new Reservation();
		reservation3.setReservationDate(cal.getTime());
		reservation3.setSentReminder(false);
		reservation3.setReserved(true);
		reservation3.setNotificationType("EMAIL");
		reservation3.setCustomer(mockCustomer);
		mockReservationList.add(reservation1);
		mockReservationList.add(reservation2);
		mockReservationList.add(reservation3);
		when(reservationRepository.findAll()).thenReturn(mockReservationList);
		
		notificationReminderScheduler.checkReservationDateAndSendReminders();
	}
}
