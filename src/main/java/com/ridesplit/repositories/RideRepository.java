package com.ridesplit.repositories;


import com.ridesplit.entity.Ride;
import com.ridesplit.entity.RideStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface RideRepository
        extends JpaRepository<Ride, Long> {
    List<Ride> findByStatus(RideStatus status);
    Page<Ride> findByRiderId(Long riderId, Pageable pageable);
    Page<Ride> findByDriverId(Long driverId, Pageable pageable);
}
