package com.mickey.FlightBookingApplication.database;

import com.mickey.FlightBookingApplication.entity.Flight;
import org.springframework.context.annotation.Bean;

import java.util.List;


public interface FlightList {
    List<Flight> getFlights();
}
