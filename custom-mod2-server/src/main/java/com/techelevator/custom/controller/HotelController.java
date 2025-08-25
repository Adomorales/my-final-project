package com.techelevator.custom.controller;

import com.techelevator.custom.dao.HotelDao;
import com.techelevator.custom.exception.DaoException;
import com.techelevator.custom.Dto.HotelDto;
import com.techelevator.custom.model.Hotel;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Validated
@RestController
@CrossOrigin
@RequestMapping("/api/hotels")
public class HotelController {
    private final HotelDao hotelDao;

    public HotelController(HotelDao hotelDao) {
        this.hotelDao = hotelDao;
    }
    @GetMapping
    public List<Hotel> getAllHotels() {
        try {
            return hotelDao.getAllHotels();
        }catch (DaoException e) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, e.getMessage());
        }
    }

    @GetMapping("/{id}")
    public Hotel getHotelById(@PathVariable int id) {
        try {
            return hotelDao.getHotelById(id);
        }catch (DaoException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, e.getMessage());
        }
    }

    @PostMapping
    @PreAuthorize("hasRole('USER') or hasRole('ADMIN')")
    public void addHotel(@Valid @RequestBody HotelDto hotelDto) {
        try {
            Hotel hotel = mapHotelDto(hotelDto);
            hotelDao.createHotel(hotel);
        }catch (DaoException e) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, e.getMessage());
        }
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('USER') or hasRole('ADMIN')")
    public void updateHotel(@PathVariable int id, @Valid @RequestBody HotelDto hotelDto) {
        try {
            Hotel hotel = mapHotelDto(hotelDto);
            hotel.setHotelId(id);
            hotelDao.updateHotel(hotel);
        }catch (DaoException e) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, e.getMessage());
        }
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public void deleteHotel(@PathVariable int id) {
        try {
            hotelDao.deleteHotel(id);
        }catch (DaoException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, e.getMessage());
        }
    }

    private Hotel mapHotelDto(HotelDto hotelDto) {
        Hotel hotel = new Hotel();
        hotel.setName(hotelDto.getName());
        hotel.setAddress(hotelDto.getAddress());
        hotel.setNightlyRate(hotelDto.getNightlyRate());
        hotel.setDestinationId(hotelDto.getDestinationId());
        return hotel;
    }
}
