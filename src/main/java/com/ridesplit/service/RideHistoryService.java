package com.ridesplit.service;

import com.ridesplit.dto.RatingRequest;
import com.ridesplit.entity.Ride;
import com.ridesplit.entity.Role;
import com.ridesplit.entity.User;
import com.ridesplit.repositories.RideRepository;
import com.ridesplit.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class RideHistoryService {

    private final RideRepository rideRepository;
    private final UserRepository userRepository;

    @Transactional(readOnly = true)
    public Page<Ride> getRideHistory(String email, int page, int size) {
        User user = userRepository.findByEmail(email).orElseThrow();
        PageRequest pageRequest = PageRequest.of(page, size, Sort.by("id").descending());

        if (user.getRole() == Role.DRIVER) {
            return rideRepository.findByDriverId(user.getId(), pageRequest);
        }
        return rideRepository.findByRiderId(user.getId(), pageRequest);
    }

    @Transactional
    public Ride submitRating(Long rideId, RatingRequest request, String email) {
        User user = userRepository.findByEmail(email).orElseThrow();
        Ride ride = rideRepository.findById(rideId).orElseThrow();

        if (user.getRole() == Role.RIDER && ride.getRider().getId() == user.getId()) {
            ride.setRiderRating(request.getRating());
            ride.setReviewByRider(request.getReview());
        } else if (user.getRole() == Role.DRIVER && ride.getDriver().getId() == user.getId()) {
            ride.setDriverRating(request.getRating());
            ride.setReviewByDriver(request.getReview());
        }

        return rideRepository.save(ride);
    }
}