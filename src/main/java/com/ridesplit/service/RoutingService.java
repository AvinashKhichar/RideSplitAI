package com.ridesplit.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.util.List;
import java.util.Map;

@Service
public class RoutingService {

    private final RestTemplate restTemplate = new RestTemplate();
    private static final String OSRM_URL = "http://router.project-osrm.org/route/v1/driving/%f,%f;%f,%f?overview=false";

    public double[] getDistanceAndDuration(double pickupLng, double pickupLat, double dropoffLng, double dropoffLat) {
        try {
            String url = String.format(OSRM_URL, pickupLng, pickupLat, dropoffLng, dropoffLat);
            Map response = restTemplate.getForObject(url, Map.class);

            if (response != null && response.containsKey("routes")) {
                List<Map<String, Object>> routes = (List<Map<String, Object>>) response.get("routes");
                if (!routes.isEmpty()) {
                    double distanceMeters = ((Number) routes.get(0).get("distance")).doubleValue();
                    double durationSeconds = ((Number) routes.get(0).get("duration")).doubleValue();
                    return new double[]{distanceMeters / 1000.0, durationSeconds / 60.0};
                }
            }
        } catch (Exception e) {
            System.err.println("Routing API failed, using fallback.");
        }
        return new double[]{5.0, 15.0};
    }
}