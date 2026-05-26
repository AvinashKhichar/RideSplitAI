package com.ridesplit.service;

import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.math.RoundingMode;

@Service
public class FareCalcuatorService {

    private static final double BASE_FARE = 25.0;
    private static final double RATE_PER_KM = 25.0;
    private static final double RATE_PER_MINUTE = 2.0;

    public BigDecimal calculateFare(double distanceKm, double durationMinutes, double surgeMultiplier) {
        double totalFare = BASE_FARE + (distanceKm * RATE_PER_KM) + (durationMinutes * RATE_PER_MINUTE);
        totalFare *= surgeMultiplier;
        return BigDecimal.valueOf(totalFare).setScale(2, RoundingMode.HALF_UP);
    }
}