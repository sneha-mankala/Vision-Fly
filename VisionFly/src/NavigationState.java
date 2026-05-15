package com.example.sensorfusion.model;

public class NavigationState {

    public double fusedPosition;
    public double confidence;
    public String primarySource;

    public NavigationState(double fusedPosition, double confidence, String primarySource) {
        this.fusedPosition = fusedPosition;
        this.confidence = confidence;
        this.primarySource = primarySource;
    }
}