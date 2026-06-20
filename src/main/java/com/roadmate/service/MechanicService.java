package com.roadmate.service;

import com.roadmate.dto.MechanicRequest;
import com.roadmate.dto.VerifyMechanicDto;
import com.roadmate.entity.Mechanic;
import com.roadmate.repository.MechanicRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MechanicService {

    private final MechanicRepository mechanicRepository;

    
    public String registerMechanic(
            MechanicRequest request) {

        Mechanic mechanic = Mechanic.builder()
                .fullName(request.getFullName())
                .email(request.getEmail())
                .phoneNumber(request.getPhoneNumber())
                .workshopName(request.getWorkshopName())
                .experience(request.getExperience())
                .verified(false)
                .build();

        mechanicRepository.save(mechanic);

        return "Mechanic Registered Successfully";
    }

    
    public List<Mechanic> getAllMechanics() {

        return mechanicRepository.findAll();
    }

    
    public String verifyMechanic(
            VerifyMechanicDto dto) {

        Mechanic mechanic = mechanicRepository
                .findById(dto.getMechanicId())
                .orElseThrow(() ->
                        new RuntimeException(
                                "Mechanic not found"));

        mechanic.setVerified(true);

        mechanicRepository.save(mechanic);

        return "Mechanic Verified Successfully";
    }
}