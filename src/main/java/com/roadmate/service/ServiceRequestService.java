package com.roadmate.service;

import com.roadmate.dto.AcceptRequestDto;
import com.roadmate.dto.ServiceRequestDto;
import com.roadmate.dto.UpdateStatusDto;
import com.roadmate.entity.Mechanic;
import com.roadmate.entity.ServiceRequest;
import com.roadmate.entity.User;
import com.roadmate.entity.Vehicle;
import com.roadmate.enums.RequestStatus;
import com.roadmate.repository.MechanicRepository;
import com.roadmate.repository.ServiceRequestRepository;
import com.roadmate.repository.UserRepository;
import com.roadmate.repository.VehicleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ServiceRequestService {

    private final ServiceRequestRepository serviceRequestRepository;
    private final UserRepository userRepository;
    private final VehicleRepository vehicleRepository;
    private final MechanicRepository mechanicRepository;

    
    public String createRequest(ServiceRequestDto requestDto) {

        User user = userRepository.findById(requestDto.getUserId())
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        Vehicle vehicle = vehicleRepository.findById(requestDto.getVehicleId())
                .orElseThrow(() ->
                        new RuntimeException("Vehicle not found"));

        ServiceRequest request = ServiceRequest.builder()
                .user(user)
                .vehicle(vehicle)
                .serviceType(requestDto.getServiceType())
                .description(requestDto.getDescription())
                .location(requestDto.getLocation())
                .build();

        serviceRequestRepository.save(request);

        return "Roadside Assistance Request Created Successfully";
    }

    
    public List<ServiceRequest> getAllRequests() {
        return serviceRequestRepository.findAll();
    }

    
    public String acceptRequest(AcceptRequestDto dto) {

        ServiceRequest request = serviceRequestRepository.findById(
                        dto.getRequestId())
                .orElseThrow(() ->
                        new RuntimeException("Request not found"));

        Mechanic mechanic = mechanicRepository.findById(
                        dto.getMechanicId())
                .orElseThrow(() ->
                        new RuntimeException("Mechanic not found"));

        request.setMechanic(mechanic);
        request.setStatus(RequestStatus.ACCEPTED);

        serviceRequestRepository.save(request);

        return "Request Accepted Successfully";
    }

    
    public String updateRequestStatus(UpdateStatusDto dto) {

        ServiceRequest request = serviceRequestRepository.findById(
                        dto.getRequestId())
                .orElseThrow(() ->
                        new RuntimeException("Request not found"));

        request.setStatus(dto.getStatus());

        serviceRequestRepository.save(request);

        return "Request Status Updated Successfully";
    }

    
    public List<ServiceRequest> getRequestsByStatus(
            RequestStatus status) {

        return serviceRequestRepository.findByStatus(status);
    }

    
    public List<ServiceRequest> getUserRequests(
            Long userId) {

        return serviceRequestRepository.findByUserId(userId);
    }

    
    public List<ServiceRequest> getMechanicJobs(
            Long mechanicId) {

        return serviceRequestRepository.findByMechanicId(mechanicId);
    }
}