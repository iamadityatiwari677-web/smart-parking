package com.parking.smartparking.dto;

import lombok.Data;

@Data
public class BookingRequest {
    private Long slotId;
    private Long vehicleId;
}