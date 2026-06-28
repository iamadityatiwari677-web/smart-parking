package com.parking.smartparking.controller;

import com.parking.smartparking.dto.BookingRequest;
import com.parking.smartparking.dto.BookingResponse;
import com.parking.smartparking.model.User;
import com.parking.smartparking.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/bookings")
public class BookingController {

    @Autowired
    private BookingService bookingService;

    @PostMapping
    public BookingResponse bookSlot(@RequestBody BookingRequest request,
                                    @AuthenticationPrincipal User user) {
        return bookingService.bookSlot(request, user);
    }

    @PutMapping("/{id}/exit")
    public BookingResponse exitParking(@PathVariable Long id) {
        return bookingService.exitParking(id);
    }

    @GetMapping("/my")
    public List<BookingResponse> getMyBookings(@AuthenticationPrincipal User user) {
        return bookingService.getMyBookings(user.getId());
    }
}