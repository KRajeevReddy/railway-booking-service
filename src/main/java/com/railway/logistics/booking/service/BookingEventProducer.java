package com.railway.logistics.booking.service;

import com.railway.logistics.booking.model.BookingRequest;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class BookingEventProducer {

    private final KafkaTemplate<String, Object> kafkaTemplate;
    private static final String TOPIC = "shipment-bookings";

    public String emitBookingCreatedEvent(BookingRequest request) {
        // In a real database app, this ID would come from your auto-increment primary key
        String generatedBookingId = UUID.randomUUID().toString();
        
        log.info("Dispatching logistics token to Confluent Cloud for ID: {}", generatedBookingId);
        
        // Pass the booking ID as the Kafka Message Key to preserve message ordering per booking
        this.kafkaTemplate.send(TOPIC, generatedBookingId, request);
        
        return generatedBookingId;
    }
}
