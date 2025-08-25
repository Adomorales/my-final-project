package com.techelevator.custom.dao;

import com.techelevator.custom.exception.DaoException;
import com.techelevator.custom.Dto.HotelDto;
import com.techelevator.custom.model.Hotel;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.rowset.SqlRowSet;
import org.springframework.stereotype.Component;

import javax.sql.DataSource;
import java.util.ArrayList;
import java.util.List;

@Component
public class JdbcHotelDao implements HotelDao{
    private final JdbcTemplate template;

    public JdbcHotelDao(DataSource dataSource) {
        this.template = new JdbcTemplate(dataSource);
    }

    @Override
    public Hotel getHotelById(int id) {
        String sql = "SELECT * FROM hotel WHERE hotel_id = ?";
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
    public List<Hotel> getAllHotels() {
        List<Hotel> hotels = new ArrayList<>();
        String sql = "SELECT * FROM hotel";
        try {
            SqlRowSet rowSet = template.queryForRowSet(sql);
            while (rowSet.next()) {
                hotels.add(mapRow(rowSet));
            }
            return hotels;
        }catch (Exception e) {
            throw new DaoException(e.getMessage());
        }
    }

    @Override
    public List<Hotel> getHotelByDestinationId(int destinationId) {
        List<Hotel> hotels = new ArrayList<>();
        String sql = "SELECT * FROM hotel WHERE destination_id = ?";
        try {
            SqlRowSet rowSet = template.queryForRowSet(sql, destinationId);
            while (rowSet.next()) {
                hotels.add(mapRow(rowSet));
            }
            return hotels;
        }catch (Exception e) {
            throw new DaoException(e.getMessage());
        }
    }

    @Override
    public List<Hotel> findingHotelByPrice(double rate) {
        List<Hotel> hotels = new ArrayList<>();
        String sql = "SELECT * FROM hotel WHERE nightly_rate = ?";
        try {
            SqlRowSet rowSet = template.queryForRowSet(sql, rate);
            while (rowSet.next()) {
                hotels.add(mapRow(rowSet));
            }
            return hotels;
        }catch (Exception e) {
            throw new DaoException(e.getMessage());
        }
    }

    @Override
    public Hotel createHotel(Hotel hotel) {
        String sql = "INSERT INTO hotel(name, address, nightly_rate, " +
                "destination_id) VALUES (?, ?, ?, ?) RETURNING hotel_id";
        try {
            Integer rowCount = template.queryForObject(sql, Integer.class,
                    hotel.getName(),
                    hotel.getAddress(),
                    hotel.getNightlyRate(),
                    hotel.getDestinationId());
            hotel.setHotelId(rowCount);
            return hotel;
        }catch (Exception e) {
            throw new DaoException(e.getMessage());
        }
    }

    @Override
    public boolean updateHotel(Hotel hotel) {
        String sql = "UPDATE hotel SET name = ?, address = ?, nightly_rate = ?, " +
                "destination_id = ? WHERE hotel_id = ?";
        try {
            int rowsAffected = template.update(sql,
                    hotel.getName(),
                    hotel.getAddress(),
                    hotel.getNightlyRate(),
                    hotel.getDestinationId(),
                    hotel.getHotelId());
            return rowsAffected > 0;
        }catch (Exception e) {
            throw new DaoException(e.getMessage());
        }
    }

    @Override
    public boolean deleteHotel(int id) {
        String sql = "DELETE FROM hotel WHERE hotel_id = ?";
        try {
            return template.update(sql, id) > 0;
        }catch (Exception e) {
            throw new DaoException(e.getMessage());
        }
    }
    private static Hotel mapRow(SqlRowSet rs) {
        Hotel hotel = new Hotel();
        hotel.setHotelId(rs.getInt("hotel_id"));
        hotel.setName(rs.getString("name"));
        hotel.setAddress(rs.getString("address"));
        hotel.setNightlyRate(rs.getDouble("nightly_rate"));
        hotel.setDestinationId(rs.getInt("destination_id"));
        return hotel;
    }
}
