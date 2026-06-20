package com.roadmate.controller;

import com.roadmate.dto.AdminDashboardDto;
import com.roadmate.service.AdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class AdminController {

    private final AdminService adminService;

    @GetMapping("/dashboard")
    public AdminDashboardDto getDashboard() {

        return adminService.getDashboardStats();
    }
}