package com.example.carbonfootprintapi.util;

import java.util.Collections;
import java.util.EnumMap;
import java.util.Map;

public class EmissionFactorUtil {

    private static final Map<TransportMode, Double> EMISSION_FACTORS;

    static {
        Map<TransportMode, Double> factors = new EnumMap<>(TransportMode.class);
        factors.put(TransportMode.ROAD, 62.0);
        factors.put(TransportMode.RAIL, 22.0);
        factors.put(TransportMode.SHIP, 16.0);
        factors.put(TransportMode.AIR, 602.0);
        EMISSION_FACTORS = Collections.unmodifiableMap(factors);
    }

    public static Double getEmissionFactor(TransportMode mode) {
        return EMISSION_FACTORS.get(mode);
    }
}
