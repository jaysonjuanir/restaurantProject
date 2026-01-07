package com.restaurant.reservation;

import java.sql.SQLException;

import org.h2.tools.Server;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class RestaurantReservationSystemApplication {

	public static void main(String[] args) {
		startH2Server();
		SpringApplication.run(RestaurantReservationSystemApplication.class, args);
	}

	private static void startH2Server() {
        try {
            Server h2Server = Server.createTcpServer("-tcp", "-tcpAllowOthers", "-tcpPort", "8092").start();
            if (h2Server.isRunning(true)) {
                System.out.println("H2 server was started and is running.");
               
            } else {
                throw new RuntimeException("Could not start H2 server.");
            }
        } catch (SQLException e) {
            throw new RuntimeException("Failed to start H2 server: ", e);
        }
    }
}
