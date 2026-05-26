package com.ridesplit.repositories;

import com.ridesplit.entity.Driver;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DriverRepository extends JpaRepository<Driver, Long> {
    Optional<Driver> findByUserEmail(String email);

    @Query(value = "SELECT * FROM drivers d WHERE d.available = true AND " +
            "(6371 * acos(cos(radians(:lat)) * cos(radians(d.latitude)) * " +
            "cos(radians(d.longitude) - radians(:lng)) + sin(radians(:lat)) * " +
            "sin(radians(d.latitude)))) < :radius", nativeQuery = true)
    List<Driver> findNearbyAvailableDrivers(@Param("lat") Double lat, @Param("lng") Double lng, @Param("radius") Double radius);
}