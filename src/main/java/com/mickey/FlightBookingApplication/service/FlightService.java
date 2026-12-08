package com.mickey.FlightBookingApplication.service;

import com.mickey.FlightBookingApplication.entity.Flight;
import com.mickey.FlightBookingApplication.repository.FlightRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Service
public class FlightService {
    private final FlightRepository flightRepository;

    public List<Flight> getAllFlightFromSourceAndDestination(String source, String destination) {
        return flightRepository.getAllFlights().stream().filter(f -> f.getSource().equalsIgnoreCase(source) && f.getDestination().equalsIgnoreCase(destination)).toList();
    }

    public List<Flight> getAllFlightFromSourceAndDestination(String source){
        return  flightRepository.getAllFlights().stream().filter(f -> f.getSource().equalsIgnoreCase(source)).toList();
    }

}
