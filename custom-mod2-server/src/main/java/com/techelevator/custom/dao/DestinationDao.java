package com.techelevator.custom.dao;

import com.techelevator.custom.model.Destination;

import java.util.List;

public interface DestinationDao {
    Destination getDestinationById(int id);
    List<Destination> getAllDestinations();
    Destination getDestinationByCity(String city);
    Destination createDestination(Destination destination);
    boolean updateDestination(Destination destination);
    boolean deleteDestination(int id);
}
