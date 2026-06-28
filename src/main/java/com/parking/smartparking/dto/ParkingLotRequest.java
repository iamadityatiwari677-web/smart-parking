package com.parking.smartparking.dto;

import lombok.Data;

@Data
public class ParkingLotRequest {
    private String name;
    private String location;
    private int totalSlots;
}