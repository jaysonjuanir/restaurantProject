package com.restaurant.notification.scheduler;

import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.restaurant.notification.entity.Reservation;
import com.restaurant.notification.repository.ReservationRepository;
import com.restaurant.notification.request.NotificationRequest.NotificationType;

@Component
public class NotificationReminderScheduler {

	@Autowired
	ReservationRepository repository;

	@Scheduled(fixedDelay = 5000) // check reservation dates for every 5 seconds
	public void checkReservationDateAndSendReminders() {
		List<Reservation> reservationList = repository.findAll();

		Date dateNow = new Date();
		Calendar cal = Calendar.getInstance();
		cal.setTime(dateNow);
		cal.add(Calendar.HOUR, 4);
		Date fourHoursTime = cal.getTime();

		List<Reservation> reservationListToRemind = reservationList.stream()
				.filter(r -> (r.getReservationDate().compareTo(fourHoursTime) <= 0)
						&& r.getReservationDate().compareTo(dateNow) >= 0)
				.collect(Collectors.toList());

		for (Reservation r : reservationListToRemind) {
			if (!r.isSentReminder() && r.isReserved()) {
				System.out.println("Sending a Reminder to Reservation ID: " + r.getId() + "");

				String message = "";
				if (r.getNotificationType().equals(NotificationType.SMS.name())) {
					System.out.println("Sent SMS!");
					message = "Reminder Successfully Sent to " + r.getCustomer().getPhoneNumber() + " via SMS!";
				} else if (r.getNotificationType().equals(NotificationType.EMAIL.name())) {
					System.out.println("Sent EMAIL!");
					message = "Reminder Successfully Sent to " + r.getCustomer().getEmail() + " via EMAIL!";
				}
				System.out.println(message);

				r.setSentReminder(true);
				repository.save(r);
			}
		}
	}
}
