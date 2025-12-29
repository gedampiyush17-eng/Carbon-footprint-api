package com.example.carbonfootprintapi.model;

import com.example.carbonfootprintapi.util.TransportMode;

public class CarbonRequest {

    private double distance;
    private double weight;
    private TransportMode transportMode;

    public double getDistance() { return distance; }
    public void setDistance(double distance) { this.distance = distance; }

    public double getWeight() { return weight; }
    public void setWeight(double weight) { this.weight = weight; }

    public TransportMode getTransportMode() { return transportMode; }
    public void setTransportMode(TransportMode transportMode) {
        this.transportMode = transportMode;
    }
}
