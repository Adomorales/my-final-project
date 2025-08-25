package com.techelevator.custom.dao;

import com.techelevator.custom.model.Vehicle;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class JdbcVehicleDaoTest extends BaseDaoTest{

    private JdbcVehicleDao dao;

    @BeforeEach
    public void setup() {
        dao = new JdbcVehicleDao(dataSource);
    }

    @Test
    public void getVehicleById_with_valid_id() {
        Vehicle vehicle = dao.getVehicleById(1);
        assertEquals(1, vehicle.getVehicleId());
        assertEquals("Sedan", vehicle.getType());
        assertEquals("Hertz", vehicle.getAgency());

        vehicle = dao.getVehicleById(2);
        assertEquals(2, vehicle.getVehicleId());
        assertEquals("SUV", vehicle.getType());
        assertEquals("Enterprise", vehicle.getAgency());

        vehicle = dao.getVehicleById(3);
        assertEquals(3, vehicle.getVehicleId());
        assertEquals("Convertible", vehicle.getType());
        assertEquals("Avis", vehicle.getAgency());
    }

    @Test
    public void getVehicleById_with_invalid_id_return_null_vehicle() {
        Vehicle vehicle = dao.getVehicleById(40);
        assertNull(vehicle);
    }
    @Test
    public void deleteVehicleById_deletes_vehicle() {
        dao.deleteVehicle(10);
    }
}
