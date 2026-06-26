package com.railway.logistics.booking.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BookingRequest {
    private String customerId;
    private String originStation;
    private String destinationStation;
    private double cargoWeightMetricTons;
    private String cargoType; // e.g., "COAL", "GRAIN", "ELECTRONICS"
}
