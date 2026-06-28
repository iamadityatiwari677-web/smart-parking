package com.parking.smartparking.controller;

import com.parking.smartparking.dto.VehicleRequest;
import com.parking.smartparking.model.User;
import com.parking.smartparking.model.Vehicle;
import com.parking.smartparking.service.VehicleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/vehicles")
public class VehicleController {

    @Autowired
    private VehicleService vehicleService;

    @PostMapping
    public Vehicle addVehicle(@RequestBody VehicleRequest request,
                              @AuthenticationPrincipal User user) {
        return vehicleService.addVehicle(request, user);
    }

    @GetMapping
    public List<Vehicle> getMyVehicles(@AuthenticationPrincipal User user) {
        return vehicleService.getMyVehicles(user.getId());
    }
}