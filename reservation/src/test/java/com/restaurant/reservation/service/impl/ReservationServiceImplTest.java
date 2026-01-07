package com.restaurant.reservation.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.when;

import java.net.ConnectException;

import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.boot.test.context.SpringBootTest;

import com.restaurant.reservation.entity.Reservation;
import com.restaurant.reservation.helper.NotificationClientHelper;
import com.restaurant.reservation.repository.ReservationRepository;
import com.restaurant.reservation.request.NotificationRequest;
import com.restaurant.reservation.request.ReservationRequest;
import com.restaurant.reservation.request.ReservationUpdateRequest;
import com.restaurant.reservation.request.ReservationRequest.NotificationType;
import com.restaurant.reservation.response.ReservationResponse;

@SpringBootTest
public class ReservationServiceImplTest {

	@Mock
	ReservationRepository reservationRepository;
	@Mock
	NotificationClientHelper helper;
	@InjectMocks
	ReservationServiceImpl reservationServiceImpl;

	@Test
	public void testCreateReservation_success() throws Exception {
		ReservationRequest request = new ReservationRequest();
		request.setName("mockName");
		request.setEmail("mockEmail");
		request.setPhoneNumber("mockPhoneNumber");
		request.setNotificationType(NotificationType.SMS);
		request.setNumberOfGuest(2);
		request.setReservationDate("02-02-2026 12:12");

		Reservation reservationEntity = new Reservation();
		reservationEntity.setId(1);
		reservationEntity.setNotificationType("SMS");

		when(reservationRepository.save(any())).thenReturn(reservationEntity);
		NotificationRequest notificationRequest = new NotificationRequest();
		notificationRequest.setId(1);
		notificationRequest.setNotificationType(NotificationRequest.NotificationType.SMS);
		when(helper.sendNotification(notificationRequest)).thenReturn(null);

		ReservationResponse response = reservationServiceImpl.createReservation(request);
		assertEquals(response.getIsSuccess(), true);
		assertEquals(response.getStatus(), 201);
	}

	@Test
	public void testCreateReservation_failed1() throws Exception {
		ReservationRequest request = new ReservationRequest();
		request.setName("mockName");
		request.setEmail("mockEmail");
		request.setPhoneNumber("mockPhoneNumber");
		request.setNotificationType(NotificationType.SMS);
		request.setNumberOfGuest(2);
		request.setReservationDate("errorDate");

		Reservation reservationEntity = new Reservation();
		reservationEntity.setId(1);
		reservationEntity.setNotificationType("SMS");

		when(reservationRepository.save(any())).thenReturn(reservationEntity);
		NotificationRequest notificationRequest = new NotificationRequest();
		notificationRequest.setId(1);
		notificationRequest.setNotificationType(NotificationRequest.NotificationType.SMS);
		when(helper.sendNotification(notificationRequest)).thenReturn(null);

		ReservationResponse response = reservationServiceImpl.createReservation(request);
		assertEquals(response.getIsSuccess(), false);
		assertEquals(response.getStatus(), 400);
	}

	@Test
	public void testCreateReservation_failed2() throws Exception {
		ReservationRequest request = new ReservationRequest();
		request.setName("mockName");
		request.setEmail("mockEmail");
		request.setPhoneNumber("mockPhoneNumber");
		request.setNotificationType(NotificationType.SMS);
		request.setNumberOfGuest(2);
		request.setReservationDate("02-02-2026 12:12");

		Reservation reservationEntity = new Reservation();
		reservationEntity.setId(1);
		reservationEntity.setNotificationType("SMS");

		when(reservationRepository.save(any())).thenReturn(reservationEntity);
		NotificationRequest notificationRequest = new NotificationRequest();
		notificationRequest.setId(1);
		notificationRequest.setNotificationType(NotificationRequest.NotificationType.SMS);
		when(helper.sendNotification(any())).thenThrow(new ConnectException("Mock Error Message"));

		ReservationResponse response = reservationServiceImpl.createReservation(request);
		assertEquals(response.getIsSuccess(), false);
		assertEquals(response.getStatus(), 500);
	}

	@Test
	public void testCancelReservation_success() {
		Reservation reservation = new Reservation();
		reservation.setId(1);
		reservation.setReserved(true);
		when(reservationRepository.findById(anyInt())).thenReturn(reservation);

		ReservationResponse response = reservationServiceImpl.cancelReservation("1");
		assertEquals(response.getIsSuccess(), true);
		assertEquals(response.getStatus(), 202);
	}

	@Test
	public void testCancelReservation_failed1() {
		Reservation reservation = new Reservation();
		reservation.setId(1);
		reservation.setReserved(false);
		when(reservationRepository.findById(anyInt())).thenReturn(reservation);

		ReservationResponse response = reservationServiceImpl.cancelReservation("1");
		assertEquals(response.getIsSuccess(), false);
		assertEquals(response.getStatus(), 403);
	}

	@Test
	public void testCancelReservation_failed2() {
		Reservation reservation = new Reservation();
		reservation.setId(1);
		reservation.setReserved(false);
		when(reservationRepository.findById(anyInt())).thenReturn(reservation);

		ReservationResponse response = reservationServiceImpl.cancelReservation("errorId");
		assertEquals(response.getIsSuccess(), false);
		assertEquals(response.getStatus(), 400);
	}

	@Test
	public void testViewReservations_success() {
		ReservationResponse response = reservationServiceImpl.viewReservations();
		assertEquals(response.getIsSuccess(), true);
		assertEquals(response.getStatus(), 200);
	}

	@Test
	public void testViewReservation_success() {
		ReservationResponse response = reservationServiceImpl.viewReservation("1");
		assertEquals(response.getIsSuccess(), true);
		assertEquals(response.getStatus(), 200);
	}

	@Test
	public void testViewReservation_failed() {
		ReservationResponse response = reservationServiceImpl.viewReservation("errorId");
		assertEquals(response.getIsSuccess(), false);
		assertEquals(response.getStatus(), 400);
	}

	@Test
	public void testUpdateReservation_success() {
		Reservation reservation = new Reservation();
		reservation.setId(1);
		reservation.setReserved(true);
		when(reservationRepository.findById(anyInt())).thenReturn(reservation);
		
		ReservationUpdateRequest reservationUpdateRequest = new ReservationUpdateRequest();
		reservationUpdateRequest.setDate("02-02-2026 12:12");
		reservationUpdateRequest.setNumberOfGuests(2);
		ReservationResponse response = reservationServiceImpl.updateReservation("2", reservationUpdateRequest);
		assertEquals(response.getIsSuccess(), true);
		assertEquals(response.getStatus(), 200);
	}

	@Test
	public void testUpdateReservation_failed1() {
		Reservation reservation = new Reservation();
		reservation.setId(1);
		reservation.setReserved(true);
		when(reservationRepository.findById(anyInt())).thenReturn(reservation);
		
		ReservationUpdateRequest reservationUpdateRequest = new ReservationUpdateRequest();
		reservationUpdateRequest.setDate("errorDate");
		reservationUpdateRequest.setNumberOfGuests(2);
		ReservationResponse response = reservationServiceImpl.updateReservation("2", reservationUpdateRequest);
		assertEquals(response.getIsSuccess(), false);
		assertEquals(response.getStatus(), 400);
	}

	@Test
	public void testUpdateReservation_failed2() {
		Reservation reservation = new Reservation();
		reservation.setId(1);
		reservation.setReserved(true);
		when(reservationRepository.findById(anyInt())).thenReturn(reservation);
		
		ReservationUpdateRequest reservationUpdateRequest = new ReservationUpdateRequest();
		reservationUpdateRequest.setDate("errorDate");
		reservationUpdateRequest.setNumberOfGuests(2);
		ReservationResponse response = reservationServiceImpl.updateReservation("errorId", reservationUpdateRequest);
		assertEquals(response.getIsSuccess(), false);
		assertEquals(response.getStatus(), 400);
	}

	@Test
	public void testUpdateReservation_failed3() {
		Reservation reservation = new Reservation();
		reservation.setId(1);
		reservation.setReserved(false);
		when(reservationRepository.findById(anyInt())).thenReturn(reservation);
		
		ReservationUpdateRequest reservationUpdateRequest = new ReservationUpdateRequest();
		reservationUpdateRequest.setDate("errorDate");
		reservationUpdateRequest.setNumberOfGuests(2);
		ReservationResponse response = reservationServiceImpl.updateReservation("1", reservationUpdateRequest);
		assertEquals(response.getIsSuccess(), false);
		assertEquals(response.getStatus(), 401);
	}
}
