package com.parking.smartparking.service;

import com.parking.smartparking.dto.VehicleRequest;
import com.parking.smartparking.model.User;
import com.parking.smartparking.model.Vehicle;
import com.parking.smartparking.repository.VehicleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class VehicleService {

    @Autowired
    private VehicleRepository vehicleRepository;

    public Vehicle addVehicle(VehicleRequest request, User user) {
        Vehicle vehicle = new Vehicle();
        vehicle.setVehicleNumber(request.getVehicleNumber());
        vehicle.setType(request.getType());
        vehicle.setUser(user);
        return vehicleRepository.save(vehicle);
    }

    public List<Vehicle> getMyVehicles(Long userId) {
        return vehicleRepository.findByUserId(userId);
    }
}