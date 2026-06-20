package com.roadmate.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AdminDashboardDto {

    private Long totalUsers;

    private Long totalVehicles;

    private Long totalMechanics;

    private Long totalRequests;

    private Long completedRequests;

    private Long pendingRequests;
}