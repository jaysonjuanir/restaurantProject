package com.restaurant.reservation.helper;

import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

import org.apache.hc.client5.http.impl.classic.CloseableHttpClient;
import org.apache.hc.client5.http.impl.classic.HttpClients;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.restaurant.reservation.request.NotificationRequest;
import com.restaurant.reservation.response.NotificationResponse;

@Component
public class NotificationClientHelper {

	public NotificationResponse sendNotification(NotificationRequest notificationRequest) throws Exception {
		CloseableHttpClient httpClient = HttpClients.createDefault();
		NotificationResponse notificationResponse = new NotificationResponse();
		try {

			ObjectMapper mapper = new ObjectMapper();
	        String notificationBody = mapper.writeValueAsString(notificationRequest);

			URL u = new URL(notificationRequest.getUrl());
			HttpURLConnection conn = (HttpURLConnection) u.openConnection();
			conn.setRequestMethod("POST");
			conn.setRequestProperty("Accept", "application/json");
			conn.setRequestProperty("Content-Type", "application/json");
			conn.setDoOutput(true);
			
			
			//=====================
			try (DataOutputStream os = new DataOutputStream(conn.getOutputStream())) { 
                os.writeBytes(notificationBody);
                os.flush();
            }
			
			int responseCode = conn.getResponseCode();

            if (responseCode == HttpURLConnection.HTTP_OK) {
                StringBuilder response = new StringBuilder();

                try (
                    BufferedReader reader = new BufferedReader( new InputStreamReader( conn.getInputStream()))) {
                    String line;
                    while ((line = reader.readLine()) != null) {
                        response.append(line); // Adds every line to response till the end of file.
                    }
                }
                System.out.println("Response: " + response.toString());
                notificationResponse = new ObjectMapper().readValue(response.toString(), NotificationResponse.class);
            }
            else {
                System.out.println("Error: HTTP Response code - " + responseCode);
            }
            conn.disconnect();
			
			return notificationResponse;
		} catch (Exception e) {
			throw e;
		} finally {
			httpClient.close();
		}
	}
}
