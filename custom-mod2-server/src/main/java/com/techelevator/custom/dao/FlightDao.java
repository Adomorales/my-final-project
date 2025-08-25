package com.techelevator.custom.dao;

import com.techelevator.custom.Dto.FlightDto;
import com.techelevator.custom.model.Flight;

import java.util.List;

public interface FlightDao {
    Flight getFlightById(int id);
    List<Flight> getAllFlight();
    List<Flight> getFlightByDestinationId(int destinationId);
    List<Flight> searchFlightByAirline(String airline);
    Flight createFlight(Flight flight);
    boolean updateFlight(Flight flight);
    boolean deleteFlight(int id);
}
