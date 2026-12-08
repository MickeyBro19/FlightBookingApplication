package com.mickey.FlightBookingApplication.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class Flight {
    private String flightNo;
    private String source;
    private String destination;
}
