package com.yash.uber.controller;

import com.yash.uber.dto.RideResponse;
import com.yash.uber.service.RideService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/driver")
public class DriverController {

    private final RideService rideService;

    public DriverController(RideService rideService) {
        this.rideService = rideService;
    }

    @GetMapping("/rides/requests")
    public ResponseEntity<List<RideResponse>> getPendingRequests(Authentication auth) {
        boolean isDriver = auth.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_DRIVER"));
        if (!isDriver) {
            return ResponseEntity.status(403).build();
        }
        List<RideResponse> rides = rideService.getAllRequestedRides();
        return ResponseEntity.ok(rides);
    }

    @PostMapping("/rides/{rideId}/accept")
    public ResponseEntity<RideResponse> acceptRide(Authentication auth,
            @PathVariable String rideId) {
        boolean isDriver = auth.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_DRIVER"));
        if (!isDriver) {
            return ResponseEntity.status(403).build();
        }
        String username = (String) auth.getPrincipal();
        RideResponse rr = rideService.acceptRide(username, rideId);
        return ResponseEntity.ok(rr);
    }
}
