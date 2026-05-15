package com.example.sensorfusion.controller;

import com.example.sensorfusion.model.NavigationState;
import com.example.sensorfusion.service.FusionService;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/nav")
@CrossOrigin
public class NavigationController {

    private final FusionService fusionService = new FusionService();

    @GetMapping("/current")
    public NavigationState getNavigation() {

        // Simulated sensor values (for demo)
        double gps = 100.5;
        double radar = 100.2;
        double imu = 0.1;
        boolean fog = true;

        return fusionService.fuse(gps, radar, imu, fog);
    }
}