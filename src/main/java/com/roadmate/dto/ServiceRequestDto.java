package com.roadmate.dto;

import com.roadmate.enums.ServiceType;
import lombok.Data;

@Data
public class ServiceRequestDto {

    private Long userId;

    private Long vehicleId;

    private Long mechanicId;

    private ServiceType serviceType;

    private String description;

    private String location;
}