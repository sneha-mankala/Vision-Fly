package com.example.sensorfusion.service;

import com.example.sensorfusion.model.NavigationState;
import org.springframework.stereotype.Service;

@Service
public class FusionService {

    public NavigationState fuse(double gps, double radar, double imu, boolean fog) {

        double gpsWeight;
        double radarWeight;
        String source;

        if (fog) {
            gpsWeight = 0.2;
            radarWeight = 0.8;
            source = "Radar Dominant (Fog Mode)";
        } else {
            gpsWeight = 0.6;
            radarWeight = 0.4;
            source = "GPS Dominant (Clear Mode)";
        }

        double fused = (gps * gpsWeight) + (radar * radarWeight);
        double finalPosition = fused + imu;

        return new NavigationState(finalPosition, 0.95, source);
    }
}