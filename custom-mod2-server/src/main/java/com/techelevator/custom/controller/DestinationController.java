package com.techelevator.custom.controller;

import com.techelevator.custom.dao.DestinationDao;
import com.techelevator.custom.exception.DaoException;
import com.techelevator.custom.Dto.DestinationDto;
import com.techelevator.custom.model.Destination;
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
@RequestMapping("/api/destinations")
public class DestinationController {

    private final DestinationDao destinationDao;

    public DestinationController(DestinationDao destinationDao) {
        this.destinationDao = destinationDao;
    }

    @GetMapping
    public List<Destination> getAllDestination() {
        try {
            return destinationDao.getAllDestinations();
        }catch (DaoException e) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, e.getMessage());
        }
    }

    @GetMapping("/{id}")
    public Destination getDestinationById(@PathVariable int id) {
        try {
            return destinationDao.getDestinationById(id);
        }catch (DaoException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, e.getMessage());
        }
    }

    @PostMapping
    @PreAuthorize("hasRole('USER') or hasRole('ADMIN')")
    public void addDestination(@Valid @RequestBody DestinationDto destinationDto) {
        try {
            Destination destination = mapDestinationDto(destinationDto);
            destinationDao.createDestination(destination);
        }catch (DaoException e) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, e.getMessage());
        }
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('USER') or hasRole('ADMIN')")
    public void updateDestination(@PathVariable int id, @Valid @RequestBody DestinationDto destinationDto) {
        try {
            Destination destination = mapDestinationDto(destinationDto);
            destination.setDestinationId(id);
            destinationDao.updateDestination(destination);
        }catch (DaoException e) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, e.getMessage());
        }
    }
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public void deleteDestination(@PathVariable int id) {
        try {
            destinationDao.deleteDestination(id);
        }catch (DaoException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, e.getMessage());
        }
    }

    private Destination mapDestinationDto(DestinationDto destinationDto) {
        Destination destination = new Destination();
        destination.setCity(destinationDto.getCity());
        destination.setCountry(destinationDto.getCountry());
        return destination;
    }
}
