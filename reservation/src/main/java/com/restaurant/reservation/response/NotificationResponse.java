package com.restaurant.reservation.response;

public class NotificationResponse {
	private Boolean isSuccess;
	private String message;
	private int status;

	public NotificationResponse() {
	}

	public NotificationResponse(Boolean isSuccess, String message, int status) {
		super();
		this.isSuccess = isSuccess;
		this.message = message;
		this.status = status;
	}

	public Boolean getIsSuccess() {
		return isSuccess;
	}

	public void setIsSuccess(Boolean isSuccess) {
		this.isSuccess = isSuccess;
	}

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

}
