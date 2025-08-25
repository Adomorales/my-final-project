package com.techelevator.custom.dao;

import com.techelevator.custom.model.Flight;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class JdbcFlightDaoTest extends BaseDaoTest {

    private JdbcFlightDao dao;

    @BeforeEach
    public void setup() {
        dao = new JdbcFlightDao(dataSource);
    }


    @Test
    public void getFlightById_with_invalid_id_return_null_flight() {
        Flight flight = dao.getFlightById(101);
        assertNull(flight);
    }

    @Test
    public void searchFlightByAirline_returns_matching_flights() {
        List<Flight> flights = dao.searchFlightByAirline("Hawaiian");
        assertEquals(3, flights.size());

        for (Flight flight : flights) {
            assertTrue(flight.getAirline().contains("Hawaiian"));
        }
    }

    @Test
    public void getFlightsDate_return_flights_on_given_date() {
        List<Flight> flights = dao.getFlightsDate("2025-07-01");
        assertEquals(1, flights.size());

        Flight flight = flights.get(0);
        assertEquals(LocalDate.parse("2025-07-01"), flight.getSetDate());
    }

    @Test
    public void deleteFlightById_deletes_flight() {
        dao.deleteFlight(35);
    }
}
