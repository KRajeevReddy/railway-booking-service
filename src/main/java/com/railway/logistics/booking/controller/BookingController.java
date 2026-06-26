package com.railway.logistics.booking.controller;

import com.railway.logistics.booking.model.BookingRequest;
import com.railway.logistics.booking.service.BookingEventProducer;
import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/bookings")
@RequiredArgsConstructor
public class BookingController {

    private final BookingEventProducer eventProducer;

    @PostMapping
    public ResponseEntity<Map<String, String>> createNewBooking(@RequestBody BookingRequest request) {
        String bookingId = eventProducer.emitBookingCreatedEvent(request);
        
        return ResponseEntity.ok(Map.of(
            "status", "ACCEPTED",
            "bookingId", bookingId,
            "message", "Logistics event dispatched successfully to message fabric."
        ));
    }
}
