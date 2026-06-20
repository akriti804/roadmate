package com.roadmate.controller;

import com.roadmate.dto.AcceptRequestDto;
import com.roadmate.dto.ServiceRequestDto;
import com.roadmate.dto.UpdateStatusDto;
import com.roadmate.entity.ServiceRequest;
import com.roadmate.enums.RequestStatus;
import com.roadmate.service.ServiceRequestService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/requests")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ServiceRequestController {

    private final ServiceRequestService serviceRequestService;

    
    @PostMapping
    public String createRequest(
            @RequestBody ServiceRequestDto requestDto) {

        return serviceRequestService.createRequest(requestDto);
    }

    
    @GetMapping
    public List<ServiceRequest> getAllRequests() {

        return serviceRequestService.getAllRequests();
    }

    
    @PutMapping("/accept")
    public String acceptRequest(
            @RequestBody AcceptRequestDto dto) {

        return serviceRequestService.acceptRequest(dto);
    }

    
    @PutMapping("/status")
    public String updateStatus(
            @RequestBody UpdateStatusDto dto) {

        return serviceRequestService
                .updateRequestStatus(dto);
    }

    
    @GetMapping("/status/{status}")
    public List<ServiceRequest> getRequestsByStatus(
            @PathVariable RequestStatus status) {

        return serviceRequestService
                .getRequestsByStatus(status);
    }

    
    @GetMapping("/user/{userId}")
    public List<ServiceRequest> getUserRequests(
            @PathVariable Long userId) {

        return serviceRequestService
                .getUserRequests(userId);
    }

    
    @GetMapping("/mechanic/{mechanicId}")
    public List<ServiceRequest> getMechanicJobs(
            @PathVariable Long mechanicId) {

        return serviceRequestService
                .getMechanicJobs(mechanicId);
    }
}