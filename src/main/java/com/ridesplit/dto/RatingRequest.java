package com.ridesplit.dto;

import lombok.Data;

@Data
public class RatingRequest {
    private Integer rating;
    private String review;
}