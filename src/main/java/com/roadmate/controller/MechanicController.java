package com.roadmate.controller;

import com.roadmate.dto.MechanicRequest;
import com.roadmate.dto.VerifyMechanicDto;
import com.roadmate.entity.Mechanic;
import com.roadmate.service.MechanicService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/mechanics")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class MechanicController {

    private final MechanicService mechanicService;

    
    @PostMapping
    public String registerMechanic(
            @RequestBody MechanicRequest request) {

        return mechanicService.registerMechanic(request);
    }

    
    @GetMapping
    public List<Mechanic> getAllMechanics() {

        return mechanicService.getAllMechanics();
    }

    
    @PutMapping("/verify")
    public String verifyMechanic(
            @RequestBody VerifyMechanicDto dto) {

        return mechanicService.verifyMechanic(dto);
    }
}