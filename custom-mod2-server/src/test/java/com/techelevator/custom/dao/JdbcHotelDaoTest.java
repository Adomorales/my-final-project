package com.techelevator.custom.dao;

import com.techelevator.custom.model.Hotel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class JdbcHotelDaoTest extends BaseDaoTest {

    private JdbcHotelDao dao;

    @BeforeEach
    public void setup() {
        dao = new JdbcHotelDao(dataSource);
    }

    @Test
    public void getHotelById_with_valid_id() {
        Hotel hotel = dao.getHotelById(1);
        assertEquals(1, hotel.getHotelId());
        assertEquals("Best Western", hotel.getName());
        assertEquals("202 Skyline Rd, Paris", hotel.getAddress());

        hotel = dao.getHotelById(2);
        assertEquals(2, hotel.getHotelId());
        assertEquals("Holiday Inn", hotel.getName());
        assertEquals("1789 Riverside Dr, Tokyo", hotel.getAddress());

        hotel = dao.getHotelById(3);
        assertEquals(3, hotel.getHotelId());
        assertEquals("Hampton Inn", hotel.getName());
        assertEquals("1486 City Center Blvd, New York", hotel.getAddress());
    }

    @Test
    public void getHotelById_with_invalid_id_return_null_hotel() {
        Hotel hotel = dao.getHotelById(88);
        assertNull(hotel);
    }

    @Test
    public void getHotelByDestinationId_returns_correct_hotel() {
        List<Hotel> hotels = dao.getHotelByDestinationId(3);
        assertEquals(1, hotels.size());

        for (Hotel hotel : hotels) {
            assertEquals("Hampton Inn", hotel.getName());
            assertEquals("1486 City Center Blvd, New York", hotel.getAddress());
            assertEquals(357.99, hotel.getNightlyRate());
            assertEquals(2, hotel.getNightsStayed());
            assertEquals(3, hotel.getDestinationId());
        }
    }

    @Test
    public void findingHotelByPrice_returns_cheapest_hotel() {

        List<Hotel> hotels = dao.findingHotelByPrice(256.99);

        for (Hotel hotel : hotels) {
            assertNotNull(hotel);
            assertEquals("Fairfield", hotel.getName());
            assertEquals(256.99, hotel.getNightlyRate());
        }
    }

    @Test
    public void deleteHotelById_deletes_hotel() {
        dao.deleteHotel(10);
    }

}
