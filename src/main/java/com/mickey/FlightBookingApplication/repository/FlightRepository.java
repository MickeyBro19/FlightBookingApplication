package com.mickey.FlightBookingApplication.repository;

import com.mickey.FlightBookingApplication.database.FlightList;
import com.mickey.FlightBookingApplication.entity.Flight;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import java.util.List;

@RequiredArgsConstructor
@Component
public class FlightRepository {

    private final FlightList flightList;

    public List<Flight> getAllFlights(){
        return flightList.getFlights();
    }
}
