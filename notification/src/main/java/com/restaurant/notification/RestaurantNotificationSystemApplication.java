package com.restaurant.notification;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class RestaurantNotificationSystemApplication {

	public static void main(String[] args) {
		SpringApplication.run(RestaurantNotificationSystemApplication.class, args);
	}

}
