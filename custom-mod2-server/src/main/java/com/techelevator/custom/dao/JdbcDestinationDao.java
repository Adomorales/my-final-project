package com.techelevator.custom.dao;

import com.techelevator.custom.exception.DaoException;
import com.techelevator.custom.Dto.DestinationDto;
import com.techelevator.custom.model.Destination;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.rowset.SqlRowSet;
import org.springframework.stereotype.Component;

import javax.sql.DataSource;
import java.util.ArrayList;
import java.util.List;

import static java.sql.Date.valueOf;
@Component
public class JdbcDestinationDao implements DestinationDao {
    private final JdbcTemplate template;
    public JdbcDestinationDao(DataSource dataSource) {
        this.template = new JdbcTemplate(dataSource);
    }

    @Override
    public Destination getDestinationById(int id) {
        String sql = "SELECT * FROM destination WHERE destination_id = ?";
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
    public List<Destination> getAllDestinations() {
        List<Destination> destinations = new ArrayList<>();
        String sql = "SELECT * FROM destination";
        try {
            SqlRowSet rowSet = template.queryForRowSet(sql);

            while (rowSet.next()) {
                destinations.add(mapRow(rowSet));
            }
            return destinations;
        }catch (Exception e) {
            throw new DaoException(e.getMessage());
        }
    }

    @Override
    public Destination getDestinationByCity(String city) {
        String sql = "SELECT * FROM destination WHERE city ILIKE ?";
        try {
            SqlRowSet rowSet = template.queryForRowSet(sql, city);
            if (rowSet.next()) {
                return mapRow(rowSet);
            }
        }catch (Exception e) {
            throw new DaoException(e.getMessage());
        }
        return null;
    }

    @Override
    public Destination createDestination(Destination destination) {
        String sql = "INSERT INTO destination (city, country) VALUES (?, ?) RETURNING destination_id";
        try {
            Integer rowCount = template.queryForObject(sql, Integer.class,
                    destination.getCity(),
                    destination.getCountry());
            destination.setDestinationId(rowCount);
            return  destination;
        } catch (Exception e) {
            throw new DaoException(e.getMessage());
        }
    }

    @Override
    public boolean updateDestination(Destination destination) {
        String sql = "UPDATE destination SET city = ?, country = ? WHERE destination_id = ?";
        try {
            int rowsAffected = template.update(sql,
                    destination.getCity(),
                    destination.getCountry(),
                    destination.getDestinationId());
            return rowsAffected > 0;
        }catch (Exception e) {
            throw new DaoException(e.getMessage());
        }
    }

    @Override
    public boolean deleteDestination(int id) {
        String sql = "DELETE FROM destination WHERE destination_id = ?";
        try {
            return template.update(sql, id) > 0;
        }catch (Exception e) {
            throw new DaoException(e.getMessage());
        }
    }

    private static Destination mapRow(SqlRowSet rs) {
        Destination destination = new Destination();
        destination.setDestinationId(rs.getInt("destination_id"));
        destination.setCity(rs.getString("city"));
        destination.setCountry(rs.getString("country"));
        return destination;
    }
}
