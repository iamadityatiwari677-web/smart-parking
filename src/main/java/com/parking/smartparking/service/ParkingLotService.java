package com.parking.smartparking.service;

import com.parking.smartparking.dto.ParkingLotRequest;
import com.parking.smartparking.model.ParkingLot;
import com.parking.smartparking.model.ParkingSlot;
import com.parking.smartparking.repository.ParkingLotRepository;
import com.parking.smartparking.repository.ParkingSlotRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ParkingLotService {

    @Autowired
    private ParkingLotRepository parkingLotRepository;

    @Autowired
    private ParkingSlotRepository parkingSlotRepository;

    public ParkingLot createLot(ParkingLotRequest request) {
        ParkingLot lot = new ParkingLot();
        lot.setName(request.getName());
        lot.setLocation(request.getLocation());
        lot.setTotalSlots(request.getTotalSlots());
        ParkingLot savedLot = parkingLotRepository.save(lot);

        // Auto create slots for this lot
        for (int i = 1; i <= request.getTotalSlots(); i++) {
            ParkingSlot slot = new ParkingSlot();
            slot.setSlotNumber("SLOT-" + i);
            slot.setStatus(ParkingSlot.SlotStatus.AVAILABLE);
            slot.setParkingLot(savedLot);
            parkingSlotRepository.save(slot);
        }
        return savedLot;
    }

    public List<ParkingLot> getAllLots() {
        return parkingLotRepository.findAll();
    }
}