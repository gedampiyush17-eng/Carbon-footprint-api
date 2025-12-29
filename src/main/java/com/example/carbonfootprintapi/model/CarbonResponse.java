package com.example.carbonfootprintapi.model;

public class CarbonResponse {

    private double distance;
    private double weight;
    private String transportMode;
    private double carbonEmission;
    private String unit;
    private String message;

    public CarbonResponse(double distance,
                          double weight,
                          String transportMode,
                          double carbonEmission,
                          String unit,
                          String message) {
        this.distance = distance;
        this.weight = weight;
        this.transportMode = transportMode;
        this.carbonEmission = carbonEmission;
        this.unit = unit;
        this.message = message;
    }

    public double getDistance() {
        return distance;
    }

    public double getWeight() {
        return weight;
    }

    public String getTransportMode() {
        return transportMode;
    }

    public double getCarbonEmission() {
        return carbonEmission;
    }

    public String getUnit() {
        return unit;
    }

    public String getMessage() {
        return message;
    }
}
