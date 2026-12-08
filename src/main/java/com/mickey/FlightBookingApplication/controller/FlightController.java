package com.mickey.FlightBookingApplication.controller;

import com.mickey.FlightBookingApplication.entity.Flight;
import com.mickey.FlightBookingApplication.service.FlightService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@RequiredArgsConstructor
@Controller
public class FlightController {
    private final FlightService flightService;

    @RequestMapping
    public String searchFlight() {
        return "search";
    }


    @RequestMapping(value = "/flightsearchresult", method = RequestMethod.POST)
    public String getFlightResults(
            @RequestParam(name = "source") String source,
            @RequestParam(name = "destination", required = false) String destination,
            Model model) {

        List<Flight> listOfSearchedFlight;

        if (destination == null || destination.isBlank()) {
            listOfSearchedFlight =
                    flightService.getAllFlightFromSourceAndDestination(source);
        } else {
            listOfSearchedFlight =
                    flightService.getAllFlightFromSourceAndDestination(source, destination);
        }

        model.addAttribute("listOfSearchedFlight", listOfSearchedFlight);

        return "success";
    }

}
