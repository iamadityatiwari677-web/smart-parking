package com.parking.smartparking.service;

import com.parking.smartparking.dto.BookingRequest;
import com.parking.smartparking.dto.BookingResponse;
import com.parking.smartparking.model.*;
import com.parking.smartparking.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.time.Duration;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private ParkingSlotRepository parkingSlotRepository;

    @Autowired
    private VehicleRepository vehicleRepository;

    public BookingResponse bookSlot(BookingRequest request, User user) {
        ParkingSlot slot = parkingSlotRepository.findById(request.getSlotId())
                .orElseThrow(() -> new RuntimeException("Slot not found!"));

        if (slot.getStatus() == ParkingSlot.SlotStatus.OCCUPIED) {
            throw new RuntimeException("Slot is already occupied!");
        }

        Vehicle vehicle = vehicleRepository.findById(request.getVehicleId())
                .orElseThrow(() -> new RuntimeException("Vehicle not found!"));

        // Mark slot as occupied
        slot.setStatus(ParkingSlot.SlotStatus.OCCUPIED);
        parkingSlotRepository.save(slot);

        // Create booking
        Booking booking = new Booking();
        booking.setUser(user);
        booking.setSlot(slot);
        booking.setVehicle(vehicle);
        booking.setEntryTime(LocalDateTime.now());
        booking.setStatus(Booking.BookingStatus.ACTIVE);
        bookingRepository.save(booking);

        return mapToResponse(booking);
    }

    public BookingResponse exitParking(Long bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found!"));

        // Set exit time
        booking.setExitTime(LocalDateTime.now());

        // Calculate bill → ₹50 per hour
        long minutes = Duration.between(
                booking.getEntryTime(), booking.getExitTime()).toMinutes();
        double hours = Math.ceil(minutes / 60.0);
        double amount = hours * 50.0;
        if (amount < 50) amount = 50; // minimum ₹50

        booking.setAmount(amount);
        booking.setStatus(Booking.BookingStatus.COMPLETED);
        bookingRepository.save(booking);

        // Free the slot
        ParkingSlot slot = booking.getSlot();
        slot.setStatus(ParkingSlot.SlotStatus.AVAILABLE);
        parkingSlotRepository.save(slot);

        return mapToResponse(booking);
    }

    public List<BookingResponse> getMyBookings(Long userId) {
        return bookingRepository.findByUserId(userId)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    private BookingResponse mapToResponse(Booking booking) {
        BookingResponse response = new BookingResponse();
        response.setId(booking.getId());
        response.setSlotNumber(booking.getSlot().getSlotNumber());
        response.setVehicleNumber(booking.getVehicle().getVehicleNumber());
        response.setLotName(booking.getSlot().getParkingLot().getName());
        response.setEntryTime(booking.getEntryTime());
        response.setExitTime(booking.getExitTime());
        response.setAmount(booking.getAmount());
        response.setStatus(booking.getStatus().name());
        return response;
    }
}