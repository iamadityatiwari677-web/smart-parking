package com.parking.smartparking.repository;

import com.parking.smartparking.model.ParkingSlot;
import com.parking.smartparking.model.ParkingSlot.SlotStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ParkingSlotRepository extends JpaRepository<ParkingSlot, Long> {
    List<ParkingSlot> findByParkingLotId(Long lotId);
    List<ParkingSlot> findByParkingLotIdAndStatus(Long lotId, SlotStatus status);
}