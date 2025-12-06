package com.yash.uber.service;

import com.yash.uber.dto.CreateRideRequest;
import com.yash.uber.dto.RideResponse;
import com.yash.uber.exception.BadRequestException;
import com.yash.uber.exception.NotFoundException;
import com.yash.uber.model.Ride;
import com.yash.uber.repository.RideRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class RideService {
    private final RideRepository rideRepository;

    public RideService(RideRepository rideRepository) {
        this.rideRepository = rideRepository;
    }

    public RideResponse createRide(String userId, CreateRideRequest req) {
        Ride ride = new Ride(userId, req.getPickupLocation(), req.getDropLocation(), "REQUESTED");
        Ride saved = rideRepository.save(ride);
        return toDto(saved);
    }

    public List<RideResponse> getUserRides(String userId) {
        return rideRepository.findByUserId(userId).stream().map(this::toDto).collect(Collectors.toList());
    }

    public List<RideResponse> getAllRequestedRides() {
        return rideRepository.findByStatus("REQUESTED").stream().map(this::toDto).collect(Collectors.toList());
    }

    public RideResponse acceptRide(String driverId, String rideId) {
        Ride r = rideRepository.findById(rideId).orElseThrow(() -> new NotFoundException("ride not found"));
        if (!"REQUESTED".equals(r.getStatus())) {
            throw new BadRequestException("ride must be in REQUESTED status");
        }
        r.setDriverId(driverId);
        r.setStatus("ACCEPTED");
        rideRepository.save(r);
        return toDto(r);
    }

    public RideResponse completeRide(String actorId, String rideId) {
        Ride r = rideRepository.findById(rideId).orElseThrow(() -> new NotFoundException("ride not found"));
        if (!"ACCEPTED".equals(r.getStatus())) {
            throw new BadRequestException("ride must be ACCEPTED to complete");
        }
        r.setStatus("COMPLETED");
        rideRepository.save(r);
        return toDto(r);
    }

    private RideResponse toDto(Ride r) {
        RideResponse rr = new RideResponse();
        rr.setId(r.getId());
        rr.setUserId(r.getUserId());
        rr.setDriverId(r.getDriverId());
        rr.setPickupLocation(r.getPickupLocation());
        rr.setDropLocation(r.getDropLocation());
        rr.setStatus(r.getStatus());
        rr.setCreatedAt(r.getCreatedAt());
        return rr;
    }
}
