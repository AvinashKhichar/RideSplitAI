package com.ridesplit.service;

import com.ridesplit.dto.DriverRequest;
import com.ridesplit.dto.LocationUpdateRequest;
import com.ridesplit.entity.Driver;
import com.ridesplit.entity.User;
import com.ridesplit.repositories.DriverRepository;
import com.ridesplit.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DriverService {

    private final DriverRepository driverRepository;
    private final UserRepository userRepository;

    public String createDriverProfile(
            DriverRequest request,
            String email
    ) {

        //System.out.println(email);

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        Driver driver = Driver.builder()
                .vehicleNumber(request.getVehicleNumber())
                .vehicleType(request.getVehicleType())
                .available(true)
                .latitude(0.0)
                .longitude(0.0)
                .user(user)
                .build();

        driverRepository.save(driver);

        return "Driver Profile Created";
    }

    public String updateLocation(
            LocationUpdateRequest request,
            String email
    ) {

        Driver driver = driverRepository
                .findByUserEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("Driver not found"));

        driver.setLatitude(request.getLatitude());

        driver.setLongitude(request.getLongitude());

        driverRepository.save(driver);

        return "Location Updated";
    }
}