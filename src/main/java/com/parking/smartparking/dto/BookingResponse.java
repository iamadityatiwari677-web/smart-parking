package com.parking.smartparking.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class BookingResponse {
    private Long id;
    private String slotNumber;
    private String vehicleNumber;
    private String lotName;
    private LocalDateTime entryTime;
    private LocalDateTime exitTime;
    private Double amount;
    private String status;
}