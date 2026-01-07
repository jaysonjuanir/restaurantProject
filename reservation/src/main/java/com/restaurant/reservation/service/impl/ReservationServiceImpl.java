package com.restaurant.reservation.service.impl;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.restaurant.reservation.entity.Customer;
import com.restaurant.reservation.entity.Reservation;
import com.restaurant.reservation.helper.NotificationClientHelper;
import com.restaurant.reservation.repository.ReservationRepository;
import com.restaurant.reservation.request.NotificationRequest;
import com.restaurant.reservation.request.NotificationRequest.NotificationType;
import com.restaurant.reservation.request.ReservationRequest;
import com.restaurant.reservation.request.ReservationUpdateRequest;
import com.restaurant.reservation.response.ReservationResponse;
import com.restaurant.reservation.service.ReservationService;

import jakarta.transaction.Transactional;

@Service
public class ReservationServiceImpl implements ReservationService {

	@Autowired
	ReservationRepository reservationRepository;
	
	@Autowired
	NotificationClientHelper notificationClientHelper;

	@Override
	public ReservationResponse createReservation(ReservationRequest reservationRequest) {
		Reservation reservationEntity = new Reservation();
		try {
			Customer customer = new Customer();
			customer.setName(reservationRequest.getName());
			customer.setEmail(reservationRequest.getEmail());
			customer.setPhoneNumber(reservationRequest.getPhoneNumber());

			reservationEntity.setCustomer(customer);
			reservationEntity.setNotificationType(reservationRequest.getNotificationType().name());
			reservationEntity.setNumberOfGuest(reservationRequest.getNumberOfGuest());
			reservationEntity.setReserved(true);
			reservationEntity.setSentReminder(false);

			// convert and format date
			Date reservationDate = formatDate(reservationRequest.getReservationDate());
			reservationEntity.setReservationDate(reservationDate);

			reservationRepository.save(reservationEntity);

			// send notification
			NotificationRequest notificationRequest = new NotificationRequest();
			notificationRequest.setId(reservationEntity.getId());
			notificationRequest.setUrl("http://localhost:8091/notification/sendNotification");
			notificationRequest.setNotificationType(NotificationType.valueOf(reservationEntity.getNotificationType()));
			notificationClientHelper.sendNotification(notificationRequest);
		} catch (ParseException pex) {
			return new ReservationResponse(false, pex.getMessage(), 400);
		} catch (Exception ex) {
			// delete the record if error encountered
			reservationRepository.delete(reservationEntity);
			return new ReservationResponse(false, ex.getMessage(), 500);
		}
		return new ReservationResponse(true, "The Reservation has been created!", 201);
	}

	private Date formatDate(String reservationDateInput) throws ParseException {
		String pattern = "MM-dd-yyyy HH:mm";
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern);
		return simpleDateFormat.parse(reservationDateInput);
	}

	@Override
	public ReservationResponse cancelReservation(String reservationId) {
		try {
			Reservation cancelReservation = reservationRepository.findById(Integer.parseInt(reservationId));

			if (!cancelReservation.isReserved()) {
				return new ReservationResponse(false,
						"Reservation ID: " + reservationId + " has already been cancelled", 403);
			}
			cancelReservation.setReserved(false);

			reservationRepository.save(cancelReservation);
			String message = "Reservation ID: " + reservationId + " has been cancelled";
			System.out.println(message);

			return new ReservationResponse(true, message, 202);
		} catch (NumberFormatException pex) {
			return new ReservationResponse(false, "Incorrect ID Format!", 400);
		}
	}

	@Override
	public ReservationResponse viewReservations() {
		List<Reservation> listOfReservations = reservationRepository.findAll();

		ReservationResponse response = new ReservationResponse(true, "Successfully Retrieved the Reservation List",
				200);
		response.setReservationList(listOfReservations);
		return response;
	}

	@Override
	public ReservationResponse viewReservation(String id) {
		try {
			Reservation reservation = reservationRepository.findById(Integer.parseInt(id));

			ReservationResponse response = new ReservationResponse(true,
					"Successfully Retrieved the Reservation Record", 200);
			response.setReservation(reservation);
			return response;
		} catch (NumberFormatException pex) {
			return new ReservationResponse(false, "Incorrect ID Format!", 400);
		}
	}

	@Override
	public ReservationResponse updateReservation(String id, ReservationUpdateRequest reservationUpdateRequest) {
		try {
			Reservation reservation = reservationRepository.findById(Integer.parseInt(id));
			if (!reservation.isReserved()) {
				throw new Exception("Cannot update the cancelled reservation");
			}
			Date reservationDate = formatDate(reservationUpdateRequest.getDate());
			reservation.setReservationDate(reservationDate);
			reservation.setNumberOfGuest(reservationUpdateRequest.getNumberOfGuests());

			reservationRepository.save(reservation);

			ReservationResponse response = new ReservationResponse(true, "Successfully Updated the Reservation Record",
					200);
			response.setReservation(reservation);
			return response;
		} catch (ParseException pex) {
			return new ReservationResponse(false, pex.getMessage(), 400);
		} catch (NumberFormatException pex) {
			return new ReservationResponse(false, "Incorrect ID Format!", 400);
		} catch (Exception e) {
			return new ReservationResponse(false, e.getMessage(), 401);
		}
	}
}
