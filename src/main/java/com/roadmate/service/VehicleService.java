package com.roadmate.service;

import com.roadmate.dto.VehicleRequest;
import com.roadmate.entity.User;
import com.roadmate.entity.Vehicle;
import com.roadmate.repository.UserRepository;
import com.roadmate.repository.VehicleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VehicleService {

    private final VehicleRepository vehicleRepository;
    private final UserRepository userRepository;

    
    public String addVehicle(VehicleRequest request) {

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Vehicle vehicle = Vehicle.builder()
                .vehicleNumber(request.getVehicleNumber())
                .vehicleType(request.getVehicleType())
                .brand(request.getBrand())
                .model(request.getModel())
                .year(request.getYear())
                .user(user)
                .build();

        vehicleRepository.save(vehicle);

        return "Vehicle Added Successfully";
    }

    
    public List<Vehicle> getUserVehicles(Long userId) {

        return vehicleRepository.findByUserId(userId);
    }

    
    public String deleteVehicle(Long vehicleId) {

        Vehicle vehicle = vehicleRepository.findById(vehicleId)
                .orElseThrow(() ->
                        new RuntimeException("Vehicle not found"));

        vehicleRepository.delete(vehicle);

        return "Vehicle Deleted Successfully";
    }
}