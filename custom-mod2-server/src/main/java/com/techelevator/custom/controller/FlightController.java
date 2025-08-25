package com.techelevator.custom.controller;

import com.techelevator.custom.dao.FlightDao;
import com.techelevator.custom.exception.DaoException;
import com.techelevator.custom.Dto.FlightDto;
import com.techelevator.custom.model.Flight;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
@Validated
@RestController
@CrossOrigin
@RequestMapping("/api/flights")
public class FlightController {
    private final FlightDao flightDao;

    public FlightController(FlightDao flightDao) {
        this.flightDao = flightDao;
    }

    @GetMapping
    public List<Flight> getAllFlights() {
        try {
            return flightDao.getAllFlight();
        }catch (DaoException e) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, e.getMessage());
        }
    }

    @GetMapping("/{id}")
    public Flight getFlightById(@PathVariable int id) {
        try {
            return flightDao.getFlightById(id);
        }catch (DaoException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, e.getMessage());
        }
    }

    @PostMapping
    @PreAuthorize("hasRole('USER') or hasRole('ADMIN')")
    public void addFlight(@Valid @RequestBody FlightDto flightDto) {
        try {
            Flight flight = mapFlightDto(flightDto);
            flightDao.createFlight(flight);
        }catch (DaoException e) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, e.getMessage());
        }
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('USER') or hasRole('ADMIN')")
    public void updateFlight(@PathVariable int id, @Valid @RequestBody FlightDto flightDto) {
        try {
            Flight flight = mapFlightDto(flightDto);
            flight.setFlightId(id);
            flightDao.updateFlight(flight);
        }catch (DaoException e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, e.getMessage());
        }
    }
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public void deleteFlight(@PathVariable int id) {
        try {
            flightDao.deleteFlight(id);
        }catch (DaoException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, e.getMessage());
        }
    }


    private Flight mapFlightDto(FlightDto flightDto) {
        Flight flight = new Flight();
        flight.setAirline(flightDto.getAirline());
        flight.setDepartureTime(flightDto.getDepartureTime());
        flight.setArrivalTime(flightDto.getArrivalTime());
        flight.setCoachPrice(flightDto.getCoachPrice());
        flight.setFirstClassPrice(flightDto.getFirstClassPrice());
        flight.setDestinationId(flightDto.getDestinationId());
        return flight;
    }
}
