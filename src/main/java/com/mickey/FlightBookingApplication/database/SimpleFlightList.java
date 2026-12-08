package com.mickey.FlightBookingApplication.database;

import com.mickey.FlightBookingApplication.entity.Flight;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class SimpleFlightList implements FlightList{

    List<Flight> listOfFlights=new ArrayList<Flight>();

    public SimpleFlightList(){
        listOfFlights.add(new Flight("A122O","LA","BERLIN"));
        listOfFlights.add(new Flight("A1222","LA","DELHI"));
        listOfFlights.add(new Flight("A1225","PARIS","BENGALURU"));
        listOfFlights.add(new Flight("A1226","PARIS","BERLIN"));
        listOfFlights.add(new Flight("A1223","KOLKATA","DELHI"));
        listOfFlights.add(new Flight("A1228","MUMBAI","GOA"));
        listOfFlights.add(new Flight("A1229","PUNE","MUMBAI"));
    }

    @Override
    public List<Flight> getFlights() {
        return listOfFlights;
    }
}
