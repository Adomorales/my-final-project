package com.techelevator.custom.model;

import java.util.Objects;

public class Hotel {

    private int hotelId;
    private String name;
    private String address;
    private double nightlyRate;
    private int destinationId;

    public Hotel() {

    }

    public int getHotelId() {
        return hotelId;
    }

    public void setHotelId(int hotelId) {
        this.hotelId = hotelId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public double getNightlyRate() {
        return nightlyRate;
    }

    public void setNightlyRate(double nightlyRate) {
        this.nightlyRate = nightlyRate;
    }

    public int getDestinationId() {
        return destinationId;
    }

    public void setDestinationId(int destinationId) {
        this.destinationId = destinationId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Hotel hotel)) return false;
        return getHotelId() == hotel.getHotelId() && getDestinationId() == hotel.getDestinationId() && Objects.equals(getName(), hotel.getName()) && Objects.equals(getAddress(), hotel.getAddress()) && Objects.equals(getNightlyRate(), hotel.getNightlyRate());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getHotelId(), getName(), getAddress(), getNightlyRate(), getDestinationId());
    }
}
