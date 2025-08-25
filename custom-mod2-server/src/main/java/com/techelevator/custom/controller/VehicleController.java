package com.techelevator.custom.controller;

import com.techelevator.custom.dao.VehicleDao;
import com.techelevator.custom.exception.DaoException;
import com.techelevator.custom.Dto.VehicleDto;
import com.techelevator.custom.model.Vehicle;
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
@RequestMapping("/api/vehicles")
public class VehicleController {

    private final VehicleDao vehicleDao;

    public VehicleController(VehicleDao vehicleDao) {
        this.vehicleDao = vehicleDao;
    }

    @GetMapping
    public List<Vehicle> getAllVehicle() {
        try {
            return vehicleDao.getAllVehicles();
        }catch (DaoException e) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, e.getMessage());
        }
    }

    @GetMapping("/{id}")
    public Vehicle getVehicleById(@PathVariable int id) {
        try {
            return vehicleDao.getVehicleById(id);
        }catch (DaoException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, e.getMessage());
        }
    }

    @PostMapping
    @PreAuthorize("hasRole('USER') or hasRole('ADMIN')")
    public void addVehicle(@Valid @RequestBody VehicleDto vehicleDto) {
        try {
            Vehicle vehicle = mapVehicleDto(vehicleDto);
            vehicleDao.createVehicle(vehicle);
        }catch (DaoException e) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, e.getMessage());
        }
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('USER') or hasRole('ADMIN')")
    public void updateVehicle(@PathVariable int id, @Valid @RequestBody VehicleDto vehicleDto) {
        try {
            Vehicle vehicle = mapVehicleDto(vehicleDto);
            vehicle.setVehicleId(id);
            vehicleDao.createVehicle(vehicle);
        }catch (DaoException e) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, e.getMessage());
        }
    }
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public void deleteVehicle(@PathVariable int id) {
        try {
            vehicleDao.deleteVehicle(id);
        }catch (DaoException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, e.getMessage());
        }
    }

    private Vehicle mapVehicleDto(VehicleDto vehicleDto) {
        Vehicle vehicle = new Vehicle();
        vehicle.setType(vehicleDto.getType());
        vehicle.setAgency(vehicleDto.getAgency());
        vehicle.setDailyRate(vehicleDto.getDailyRate());
        vehicle.setDestinationId(vehicleDto.getDestinationId());
        return vehicle;
    }
}
