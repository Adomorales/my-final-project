package com.techelevator.custom.dao;


import com.techelevator.custom.model.Destination;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class JdbcDestinationDaoTest extends BaseDaoTest{

    private JdbcDestinationDao dao;

    @BeforeEach
    public void setup() {
        dao = new JdbcDestinationDao(dataSource);
    }

    @Test
    public void getDestinationById_with_valid_id() {
        Destination destination = dao.getDestinationById(1);
        assertEquals(1, destination.getDestinationId());
        assertEquals("Paris", destination.getCity());
        assertEquals("France", destination.getCountry());

        destination = dao.getDestinationById(2);
        assertEquals(2, destination.getDestinationId());
        assertEquals("Tokyo", destination.getCity());
        assertEquals("Japan", destination.getCountry());


        destination = dao.getDestinationById(3);
        assertEquals(3, destination.getDestinationId());
        assertEquals("New York", destination.getCity());
        assertEquals("USA", destination.getCountry());
    }

    @Test
    public void  getDestinationById_with_invalid_id_return_null_destination() {
        Destination destination = dao.getDestinationById(70);
        assertNull(destination);
    }

    @Test
    public void getDestinationsDate_with_valid_date_returns() {
        String date1 = "2025-05-10";
        List<Destination> destinations = dao.getDestinationsDate(date1);
        for (Destination destination : destinations) {
            assertEquals(LocalDate.parse(date1), destination.getTimeDeparted());
        }

        String date2 = "2024-07-01";
        List<Destination> destinations1 = dao.getDestinationsDate(date2);
        for (Destination destination : destinations1) {
            assertEquals(LocalDate.parse(date2), destination.getTimeDeparted());
        }

        String date3 = "2019-05-10";
        List<Destination> destinations2 = dao.getDestinationsDate(date3);
        for (Destination destination : destinations2) {
            assertEquals(LocalDate.parse(date3), destination.getTimeDeparted());
        }
    }

    @Test
    public void getDestinationsDate_with_valid_date_returns_empty() {
        String invalidDate = "2029-05-11";
        List<Destination> destinations = dao.getDestinationsDate(invalidDate);
        assertTrue(destinations.isEmpty());
    }

    @Test
    public void getDestinationByCity_with_valid_city_returns() {
        String city1 = "Tokyo";
        Destination destination = dao.getDestinationByCity(city1);
        assertNotNull(destination);
        assertEquals(city1, destination.getCity());

        String city2 = "Rome";
        Destination destination1 = dao.getDestinationByCity(city2);
        assertNotNull(destination1);
        assertEquals(city2, destination1.getCity());

        String city3 = "Madrid";
        Destination destination2 = dao.getDestinationByCity(city3);
        assertNotNull(destination2);
        assertEquals(city3, destination2.getCity());
    }

    @Test
    public void getDestinationByCity_with_invalid_city_returns_null() {
        String city = "Hong Kong";
        Destination destination = dao.getDestinationByCity(city);
        assertNull(destination);
    }

    @Test
    public void createDestination_creates_destination() {
        Destination destination = new Destination();
        destination.setDestinationId(10);
        destination.setCity("San Diego");
        destination.setCountry("USA");
        destination.setTimeDeparted(LocalDate.parse("2026-01-01"));

        Destination create = dao.createDestination(destination);

        Destination creates = dao.getDestinationById(create.getDestinationId());
        assertEquals("San Diego", creates.getCity());
        assertEquals("USA", creates.getCountry());
        assertEquals(LocalDate.parse("2026-01-01"), creates.getTimeDeparted());
    }

    @Test
    public void deleteDestinationById_deletes_destination() {
        dao.deleteDestination(10);
    }

}
