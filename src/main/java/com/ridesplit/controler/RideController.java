package com.ridesplit.controler;

import com.ridesplit.dto.RideRequest;
import com.ridesplit.entity.Driver;
import com.ridesplit.entity.Ride;
import com.ridesplit.entity.RideStatus;
import com.ridesplit.service.RideService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/rides")
@RequiredArgsConstructor
public class RideController {

    private final RideService rideService;

    @PostMapping
    public ResponseEntity<Ride> requestRide(@RequestBody RideRequest request, Authentication authentication) {
        return new ResponseEntity<>(rideService.createRide(request, authentication.getName()), HttpStatus.CREATED);
    }

    @GetMapping("/nearby-drivers")
    public ResponseEntity<List<Driver>> getNearbyDrivers(
            @RequestParam Double lat,
            @RequestParam Double lng,
            @RequestParam(defaultValue = "5.0") Double radius) {
        return ResponseEntity.ok(rideService.findNearbyDrivers(lat, lng, radius));
    }

    @PatchMapping("/{rideId}/status")
    public ResponseEntity<Ride> updateRideStatus(
            @PathVariable Long rideId,
            @RequestParam RideStatus status,
            Authentication authentication) {
        return ResponseEntity.ok(rideService.updateRideStatus(rideId, status, authentication.getName()));
    }
}