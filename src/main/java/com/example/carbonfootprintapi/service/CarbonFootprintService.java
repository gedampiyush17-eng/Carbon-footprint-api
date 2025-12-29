package com.example.carbonfootprintapi.service;

import com.example.carbonfootprintapi.model.CarbonRequest;
import com.example.carbonfootprintapi.model.CarbonResponse;
import com.example.carbonfootprintapi.util.TransportMode;
import com.example.carbonfootprintapi.util.EmissionFactorUtil;
import org.springframework.stereotype.Service;

@Service
public class CarbonFootprintService {

    public CarbonResponse processCarbonData(CarbonRequest request) {

        if (request.getDistance() <= 0 || request.getWeight() <= 0) {
            throw new IllegalArgumentException(
                    "Distance and weight must be greater than zero"
            );
        }

        TransportMode mode = request.getTransportMode();

        if (mode == null) {
            throw new IllegalArgumentException("Transport mode is required");
        }

        double emissionFactor =
                EmissionFactorUtil.getEmissionFactor(mode);

        double weightInTons = request.getWeight() / 1000;
        double emissionInGrams =
                request.getDistance() * weightInTons * emissionFactor;
        double emissionInKg = emissionInGrams / 1000;

        return new CarbonResponse(
                request.getDistance(),
                request.getWeight(),
                mode.name(),
                emissionInKg,
                "kg CO2",
                "Estimated carbon footprint calculated successfully"
        );
    }


}
