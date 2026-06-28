package com.parking.smartparking.dto;

import lombok.Data;

@Data
public class VehicleRequest {
    private String vehicleNumber;
    private String type;
}