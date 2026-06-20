package com.roadmate.service;

import com.roadmate.dto.AdminDashboardDto;
import com.roadmate.enums.RequestStatus;
import com.roadmate.repository.MechanicRepository;
import com.roadmate.repository.ServiceRequestRepository;
import com.roadmate.repository.UserRepository;
import com.roadmate.repository.VehicleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AdminService {

    private final UserRepository userRepository;
    private final VehicleRepository vehicleRepository;
    private final MechanicRepository mechanicRepository;
    private final ServiceRequestRepository serviceRequestRepository;

    public AdminDashboardDto getDashboardStats() {

        return new AdminDashboardDto(
                userRepository.count(),
                vehicleRepository.count(),
                mechanicRepository.count(),
                serviceRequestRepository.count(),
                serviceRequestRepository.countByStatus(
                        RequestStatus.COMPLETED),
                serviceRequestRepository.countByStatus(
                        RequestStatus.PENDING)
        );
    }
}