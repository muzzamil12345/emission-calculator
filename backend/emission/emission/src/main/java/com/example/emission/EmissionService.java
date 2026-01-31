package com.example.emission;

import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.Map;

@Service
public class EmissionService {

    public Map<String, Object> calculateEmission(String vehicle, double distance,
                                                 int passengers, int trips,
                                                 int tripsDaily, int tripsMonthly,
                                                 int tripsYearly, int days) {

        // India-specific emission factors (kg CO₂ per km per passenger)
        double factor = switch (vehicle.toLowerCase()) {
            case "car" -> 0.17;
            case "bus" -> 0.027;
            case "train" -> 0.042;
            case "metro" -> 0.042;
            case "aeroplane" -> 0.26;
            case "bike" -> 0.05;   // indirect emissions from food energy
            case "walk" -> 0.05;
            default -> 0.17;
        };

        int effectiveDays = (days > 0) ? days : 22;

        // Base emission = factor × distance × passengers
        double baseEmission = factor * distance * passengers;

        // Apply multipliers
        int totalTrips = Math.max(trips, 1);
        if (tripsDaily > 0) totalTrips *= tripsDaily;
        if (tripsMonthly > 0) totalTrips *= tripsMonthly;
        if (tripsYearly > 0) totalTrips *= tripsYearly;
        totalTrips *= effectiveDays;

        double totalEmission = baseEmission * totalTrips;


        double emissionPerPassenger = totalEmission / Math.max(passengers, 1);
        double emissionPerDay = totalEmission / effectiveDays;
        double emissionPerWeek = emissionPerDay * 7;
        double emissionPerMonth = emissionPerDay * 30;
        double emissionPerTrip = (totalTrips > 0) ? totalEmission / totalTrips : 0;



        Map<String, Object> result = new HashMap<>();
        result.put("vehicle", vehicle);
        result.put("distance", distance);
        result.put("passengers", passengers);
        result.put("trips", trips);
        result.put("tripsDaily", tripsDaily);
        result.put("tripsMonthly", tripsMonthly);
        result.put("tripsYearly", tripsYearly);
        result.put("days", effectiveDays);
        result.put("co2e", totalEmission);
        result.put("co2e_unit", "kg");
        result.put("source", "India GHG Program / IPCC / GLEC");
        result.put("emission_per_passenger", emissionPerPassenger);
        result.put("emission_per_day", emissionPerDay);
        result.put("emission_per_week", emissionPerWeek);
        result.put("emission_per_month", emissionPerMonth);
        result.put("emission_per_trip", emissionPerTrip);

        return result;
    }
}
