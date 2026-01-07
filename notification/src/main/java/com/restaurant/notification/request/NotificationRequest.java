package com.restaurant.notification.request;

public class NotificationRequest {

	private int id;
	private NotificationType notificationType;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public NotificationType getNotificationType() {
		return notificationType;
	}

	public void setNotificationType(NotificationType notificationType) {
		this.notificationType = notificationType;
	}

	public enum NotificationType {
		SMS, EMAIL
	}
}
