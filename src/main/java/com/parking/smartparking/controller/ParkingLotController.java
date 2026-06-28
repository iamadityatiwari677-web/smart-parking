package com.parking.smartparking.controller;

import com.parking.smartparking.dto.ParkingLotRequest;
import com.parking.smartparking.model.ParkingLot;
import com.parking.smartparking.model.ParkingSlot;
import com.parking.smartparking.repository.ParkingSlotRepository;
import com.parking.smartparking.service.ParkingLotService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/lots")
public class ParkingLotController {

    @Autowired
    private ParkingLotService parkingLotService;

    @Autowired
    private ParkingSlotRepository parkingSlotRepository;

    @PostMapping
    public ParkingLot createLot(@RequestBody ParkingLotRequest request) {
        return parkingLotService.createLot(request);
    }

    @GetMapping
    public List<ParkingLot> getAllLots() {
        return parkingLotService.getAllLots();
    }

    @GetMapping("/{id}/slots")
    public List<ParkingSlot> getSlots(@PathVariable Long id) {
        return parkingSlotRepository.findByParkingLotId(id);
    }

    @GetMapping("/{id}/slots/available")
    public List<ParkingSlot> getAvailableSlots(@PathVariable Long id) {
        return parkingSlotRepository.findByParkingLotIdAndStatus(
                id, ParkingSlot.SlotStatus.AVAILABLE);
    }
}