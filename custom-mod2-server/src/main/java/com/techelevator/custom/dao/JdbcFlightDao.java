package com.techelevator.custom.dao;

import com.techelevator.custom.exception.DaoException;
import com.techelevator.custom.Dto.FlightDto;
import com.techelevator.custom.model.Flight;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.rowset.SqlRowSet;
import org.springframework.stereotype.Component;

import javax.sql.DataSource;
import java.util.ArrayList;
import java.util.List;

@Component
public class JdbcFlightDao implements FlightDao {
    private final JdbcTemplate template;

    public JdbcFlightDao(DataSource dataSource) {
        this.template = new JdbcTemplate(dataSource);
    }

    @Override
    public Flight getFlightById(int id) {
        String sql = "SELECT * FROM flight WHERE flight_id = ?";
        try {
            SqlRowSet rowSet = template.queryForRowSet(sql, id);
            if (rowSet.next()) {
                return mapRow(rowSet);
            }
        }catch (Exception e) {
            throw new DaoException(e.getMessage());
        }
        return null;
    }

    @Override
    public List<Flight> getAllFlight() {
        List<Flight> flights = new ArrayList<>();
        String sql = "SELECT * FROM flight";
        try {
            SqlRowSet rowSet = template.queryForRowSet(sql);
            while (rowSet.next()) {
                flights.add(mapRow(rowSet));
            }
            return flights;
        }catch (Exception e) {
            throw new DaoException(e.getMessage());
        }
    }

    @Override
    public List<Flight> getFlightByDestinationId(int destinationId) {
        List<Flight> flights = new ArrayList<>();
        String sql = "SELECT * FROM flight WHERE destination_id = ?";
        try {
            SqlRowSet rowSet = template.queryForRowSet(sql, destinationId);
            while (rowSet.next()) {
                flights.add(mapRow(rowSet));
            }
            return flights;
        }catch (Exception e) {
            throw new DaoException(e.getMessage());
        }
    }

    @Override
    public List<Flight> searchFlightByAirline(String airline) {
        List<Flight> flights = new ArrayList<>();
        String sql = "SELECT * FROM flight WHERE airline ILIKE ?";
        try {
            SqlRowSet rowSet = template.queryForRowSet(sql, "%" + airline + "%");
            while (rowSet.next()) {
                flights.add(mapRow(rowSet));
            }
            return flights;
        }catch (Exception e) {
            throw new DaoException(e.getMessage());
        }
    }

    @Override
    public Flight createFlight(Flight flight) {
        String sql = "INSERT INTO flight (airline, departure_time, arrival_time, coach_price, " +
                "first_class_price, destination_id) VALUES (?, ?, ?, ?, ?, ?) RETURNING flight_id";
        try {
            Integer rowCount = template.queryForObject(sql, Integer.class,
                    flight.getAirline(),
                    flight.getDepartureTime(),
                    flight.getArrivalTime(),
                    flight.getCoachPrice(),
                    flight.getFirstClassPrice(),
                    flight.getDestinationId());
            flight.setFlightId(rowCount);
            return flight;
        }catch (Exception e) {
            throw new DaoException(e.getMessage());
        }
    }

    @Override
    public boolean updateFlight(Flight flight) {
        String sql = "UPDATE flight SET airline = ?, departure_time = ?," +
                " arrival_time = ?, coach_price = ?, first_class_price = ?, destination_id = ? WHERE flight_id = ?";
        try {
            int rowsAffected = template.update(sql,
                    flight.getAirline(),
                    flight.getDepartureTime(),
                    flight.getArrivalTime(),
                    flight.getCoachPrice(),
                    flight.getFirstClassPrice(),
                    flight.getDestinationId(),
                    flight.getFlightId());
            return rowsAffected > 0;
        }catch (Exception e) {
            throw new DaoException(e.getMessage());
        }
    }

    @Override
    public boolean deleteFlight(int id) {
        String sql = "DELETE FROM flight WHERE flight_id = ?";
        try {
            return template.update(sql, id) > 0;
        }catch (Exception e) {
            throw new DaoException(e.getMessage());
        }
    }

    private static Flight mapRow(SqlRowSet rs) {
        Flight flight = new Flight();
        flight.setFlightId(rs.getInt("flight_id"));
        flight.setAirline(rs.getString("airline"));
        flight.setDepartureTime(rs.getTime("departure_time").toLocalTime());
        flight.setArrivalTime(rs.getTime("arrival_time").toLocalTime());
        flight.setCoachPrice(rs.getDouble("coach_price"));
        flight.setFirstClassPrice(rs.getDouble("first_class_price"));
        flight.setDestinationId(rs.getInt("destination_id"));
        return flight;
    }

}
