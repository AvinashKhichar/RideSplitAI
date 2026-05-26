package com.ridesplit.dto;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LocationMessage {
    private Long rideId;
    private Long driverId;
    private Double latitude;
    private Double longitude;
}