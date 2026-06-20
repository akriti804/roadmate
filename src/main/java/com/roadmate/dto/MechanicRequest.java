package com.roadmate.dto;

import lombok.Data;

@Data
public class MechanicRequest {

    private String fullName;
    private String email;
    private String phoneNumber;
    private String workshopName;
    private Integer experience;
}