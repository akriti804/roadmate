package com.roadmate.dto;

import lombok.Data;

@Data
public class VehicleRequest {

    private String vehicleNumber;
    private String vehicleType;
    private String brand;
    private String model;
    private Integer year;
    private Long userId;
}