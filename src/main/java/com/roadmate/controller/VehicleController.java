package com.roadmate.controller;

import com.roadmate.dto.VehicleRequest;
import com.roadmate.entity.Vehicle;
import com.roadmate.service.VehicleService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/vehicles")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class VehicleController {

    private final VehicleService vehicleService;

    
    @PostMapping
    public String addVehicle(
            @RequestBody VehicleRequest request) {

        return vehicleService.addVehicle(request);
    }

    
    @GetMapping("/user/{userId}")
    public List<Vehicle> getUserVehicles(
            @PathVariable Long userId) {

        return vehicleService.getUserVehicles(userId);
    }

    
    @DeleteMapping("/{vehicleId}")
    public String deleteVehicle(
            @PathVariable Long vehicleId) {

        return vehicleService.deleteVehicle(vehicleId);
    }
}