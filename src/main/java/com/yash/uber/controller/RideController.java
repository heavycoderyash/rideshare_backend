package com.yash.uber.controller;

import com.yash.uber.dto.CreateRideRequest;
import com.yash.uber.dto.RideResponse;
import com.yash.uber.service.RideService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class RideController {

    private final RideService rideService;

    public RideController(RideService rideService) {
        this.rideService = rideService;
    }

    @PostMapping("/rides")
    public ResponseEntity<RideResponse> createRide(Authentication auth,
            @Valid @RequestBody CreateRideRequest req) {
        String username = (String) auth.getPrincipal();
        RideResponse rideResponse = rideService.createRide(username, req);
        return ResponseEntity.ok(rideResponse);
    }

    @PostMapping("/rides/{rideId}/complete")
    public ResponseEntity<RideResponse> completeRide(Authentication auth,
            @PathVariable String rideId) {
        String username = (String) auth.getPrincipal();
        RideResponse rideResponse = rideService.completeRide(username, rideId);
        return ResponseEntity.ok(rideResponse);
    }

    @GetMapping("/user/rides")
    public ResponseEntity<List<RideResponse>> getMyRides(Authentication auth) {
        String username = (String) auth.getPrincipal();
        List<RideResponse> rides = rideService.getUserRides(username);
        return ResponseEntity.ok(rides);
    }
}
