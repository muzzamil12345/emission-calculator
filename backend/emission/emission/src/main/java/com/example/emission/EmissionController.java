package com.example.emission;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class EmissionController {

    private final EmissionService emissionService;

    public EmissionController(EmissionService emissionService) {
        this.emissionService = emissionService;
    }

    @PostMapping("/emission")
    public ResponseEntity<?> calculateEmission(@RequestBody Map<String, Object> payload) {
        try {
            String vehicle = (String) payload.get("vehicle");
            double distance = Double.parseDouble(payload.get("distance").toString());
            int passengers = Integer.parseInt(payload.getOrDefault("passengers", 1).toString());
            int trips = Integer.parseInt(payload.getOrDefault("trips", 1).toString());
            int tripsDaily = Integer.parseInt(payload.getOrDefault("tripsDaily", 0).toString());
            int tripsMonthly = Integer.parseInt(payload.getOrDefault("tripsMonthly", 0).toString());
            int tripsYearly = Integer.parseInt(payload.getOrDefault("tripsYearly", 0).toString());
            int days = Integer.parseInt(payload.getOrDefault("days", 0).toString());

            Map<String, Object> result = emissionService.calculateEmission(
                    vehicle, distance, passengers, trips, tripsDaily, tripsMonthly, tripsYearly, days
            );

            return ResponseEntity.ok(result);

        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body(Map.of("error", "Backend crashed: " + e.getMessage()));
        }
    }
}
