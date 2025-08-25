package com.techelevator.custom.dao;

import com.techelevator.custom.exception.DaoException;
import com.techelevator.custom.Dto.VehicleDto;
import com.techelevator.custom.model.Vehicle;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.rowset.SqlRowSet;
import org.springframework.stereotype.Component;

import javax.sql.DataSource;
import java.util.ArrayList;
import java.util.List;

@Component
public class JdbcVehicleDao implements VehicleDao {
    private final JdbcTemplate template;

    public JdbcVehicleDao(DataSource dataSource) {
        this.template = new JdbcTemplate(dataSource);
    }

    @Override
    public Vehicle getVehicleById(int id) {
        String sql = "SELECT * FROM vehicle WHERE vehicle_id = ?";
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
    public List<Vehicle> getAllVehicles() {
        List<Vehicle> vehicles = new ArrayList<>();
        String sql = "SELECT * FROM vehicle";
        try {
            SqlRowSet rowSet = template.queryForRowSet(sql);
            while (rowSet.next()) {
                vehicles.add(mapRow(rowSet));
            }
            return vehicles;
        }catch (Exception e) {
            throw new DaoException(e.getMessage());
        }
    }

    @Override
    public List<Vehicle> getVehiclesByAgency(String agency) {
        List<Vehicle> vehicles = new ArrayList<>();
        String sql = "SELECT * FROM vehicle WHERE agency = ?";
        try {
            SqlRowSet rowSet = template.queryForRowSet(sql, agency);
            while (rowSet.next()) {
                vehicles.add(mapRow(rowSet));
            }
            return vehicles;
        }catch (Exception e) {
            throw new DaoException(e.getMessage());
        }
    }

    @Override
    public List<Vehicle> getVehiclesLowestRate(double rate) {
        List<Vehicle> vehicles = new ArrayList<>();
        String sql = "SELECT * FROM vehicle WHERE daily_rate <= ?";
        try {
            SqlRowSet rowSet = template.queryForRowSet(sql, rate);
            while (rowSet.next()) {
                vehicles.add(mapRow(rowSet));
            }
            return vehicles;
        }catch (Exception e) {
            throw new DaoException(e.getMessage());
        }
    }

    @Override
    public Vehicle createVehicle(Vehicle vehicle) {
        String sql = "INSERT INTO vehicle(type, agency, daily_rate, destination_id) VALUES (?, ?, ?, ?) RETURNING vehicle_id";
        try {
            Integer rowCount = template.queryForObject(sql, Integer.class,
                    vehicle.getType(),
                    vehicle.getAgency(),
                    vehicle.getDailyRate(),
                    vehicle.getDestinationId());
            vehicle.setVehicleId(rowCount);
            return vehicle;
        }catch (Exception e) {
            throw new DaoException(e.getMessage());
        }
    }

    @Override
    public boolean updateVehicle(Vehicle vehicle) {
        String sql = "UPDATE vehicle SET type = ?, agency = ?, daily_rate = ?, destination_id = ? WHERE vehicle_id = ?";
        try {
            int rowsAffected = template.update(sql,
                    vehicle.getType(),
                    vehicle.getAgency(),
                    vehicle.getDailyRate(),
                    vehicle.getDestinationId(),
                    vehicle.getVehicleId());
            return rowsAffected > 0;
        }catch (Exception e) {
            throw new DaoException(e.getMessage());
        }
    }

    @Override
    public boolean deleteVehicle(int id) {
        String sql = "DELETE FROM vehicle WHERE vehicle_id = ?";
        try {
            return template.update(sql, id) > 0;
        }catch (Exception e) {
            throw new DaoException(e.getMessage());
        }
    }
    private static Vehicle mapRow(SqlRowSet rs) {
        Vehicle vehicle = new Vehicle();
        vehicle.setVehicleId(rs.getInt("vehicle_id"));
        vehicle.setType(rs.getString("type"));
        vehicle.setAgency(rs.getString("agency"));
        vehicle.setDailyRate(rs.getDouble("daily_rate"));
        vehicle.setDestinationId(rs.getInt("destination_id"));
        return vehicle;
    }
}
