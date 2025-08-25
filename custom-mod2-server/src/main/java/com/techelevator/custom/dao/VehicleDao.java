package com.techelevator.custom.dao;

import com.techelevator.custom.Dto.VehicleDto;
import com.techelevator.custom.model.Vehicle;

import java.util.List;

public interface VehicleDao {
    Vehicle getVehicleById(int id);
    List<Vehicle> getAllVehicles();
    List<Vehicle> getVehiclesByAgency(String agency);
    List<Vehicle> getVehiclesLowestRate(double rate);
    Vehicle createVehicle(Vehicle vehicle);
    boolean updateVehicle(Vehicle vehicle);
    boolean deleteVehicle(int id);
}
