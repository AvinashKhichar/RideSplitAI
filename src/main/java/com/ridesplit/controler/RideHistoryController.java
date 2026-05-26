package com.ridesplit.controler;

import com.ridesplit.dto.RatingRequest;
import com.ridesplit.entity.Ride;
import com.ridesplit.service.RideHistoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/rides")
@RequiredArgsConstructor
public class RideHistoryController {

    private final RideHistoryService rideHistoryService;

    @GetMapping("/history")
    public ResponseEntity<Page<Ride>> getHistory(
            Authentication authentication,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(rideHistoryService.getRideHistory(authentication.getName(), page, size));
    }

    @PostMapping("/{rideId}/rate")
    public ResponseEntity<Ride> rateRide(
            @PathVariable Long rideId,
            @RequestBody RatingRequest request,
            Authentication authentication) {
        return ResponseEntity.ok(rideHistoryService.submitRating(rideId, request, authentication.getName()));
    }
}