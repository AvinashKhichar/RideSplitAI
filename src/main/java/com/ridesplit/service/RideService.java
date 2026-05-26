package com.ridesplit.service;

import com.ridesplit.dto.RideRequest;
import com.ridesplit.entity.*;
import com.ridesplit.repositories.DriverRepository;
import com.ridesplit.repositories.RideRepository;
import com.ridesplit.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RideService {

    private final RideRepository rideRepository;
    private final UserRepository userRepository;
    private final DriverRepository driverRepository;
    private final RoutingService routingService;
    private final FareCalcuatorService fareCalcuatorService;
    private final EmailService emailService;

    @Transactional
    public Ride createRide(RideRequest request, String email) {
        User rider = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        double[] routeDetails = routingService.getDistanceAndDuration(
                request.getPickupLng(), request.getPickupLat(),
                request.getDropoffLng(), request.getDropoffLat()
        );

        BigDecimal calculatedFare = fareCalcuatorService.calculateFare(
                routeDetails[0], routeDetails[1], 1.0
        );

        Ride ride = Ride.builder()
                .pickupLocation(request.getPickupLocation())
                .destinationLocation(request.getDestinationLocation())
                .pickupLat(request.getPickupLat())
                .pickupLng(request.getPickupLng())
                .dropoffLat(request.getDropoffLat())
                .dropoffLng(request.getDropoffLng())
                .fare(calculatedFare)
                .status(RideStatus.REQUESTED)
                .rider(rider)
                .build();

        Ride savedRide = rideRepository.save(ride);

        emailService.sendEmail(
                rider.getEmail(),
                "Ride Requested",
                "Hello " + rider.getName() + ",\n\nYour ride from " + request.getPickupLocation() +
                        " to " + request.getDestinationLocation() + " has been requested. Estimated fare: ₹" + calculatedFare
        );

        return savedRide;
    }

    @Transactional(readOnly = true)
    public List<Driver> findNearbyDrivers(Double lat, Double lng, Double radiusInKm) {
        return driverRepository.findNearbyAvailableDrivers(lat, lng, radiusInKm);
    }

    @Transactional
    public Ride updateRideStatus(Long rideId, RideStatus status, String email) {
        Ride ride = rideRepository.findById(rideId)
                .orElseThrow(() -> new RuntimeException("Ride not found"));

        ride.setStatus(status);

        if (status == RideStatus.COMPLETED || status == RideStatus.CANCELLED) {
            if (ride.getDriver() != null) {
                Driver driver = driverRepository.findByUserEmail(ride.getDriver().getEmail())
                        .orElseThrow(() -> new RuntimeException("Driver not found"));
                driver.setAvailable(true);
                driverRepository.save(driver);
            }
        }

        return rideRepository.save(ride);
    }
}