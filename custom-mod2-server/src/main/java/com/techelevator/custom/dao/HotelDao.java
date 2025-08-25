package com.techelevator.custom.dao;

import com.techelevator.custom.Dto.HotelDto;
import com.techelevator.custom.model.Hotel;

import java.util.List;

public interface HotelDao {
    Hotel getHotelById(int id);
    List<Hotel> getAllHotels();
    List<Hotel> getHotelByDestinationId(int destinationId);
    List<Hotel> findingHotelByPrice(double rate);
    Hotel createHotel(Hotel hotel);
    boolean updateHotel(Hotel hotel);
    boolean deleteHotel(int id);
}
