package com.techelevator.custom.Dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.Objects;

public class HotelDto {
    private int hotelId;
    @NotBlank
    private String name;
    @NotBlank
    private String address;
    @NotNull
    private double nightlyRate;
    private int destinationId;

    public HotelDto() {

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
        if (!(o instanceof HotelDto hotelDto)) return false;
        return getHotelId() == hotelDto.getHotelId()  && getDestinationId() == hotelDto.getDestinationId() && Objects.equals(getName(), hotelDto.getName()) && Objects.equals(getAddress(), hotelDto.getAddress()) && Objects.equals(getNightlyRate(), hotelDto.getNightlyRate());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getHotelId(), getName(), getAddress(), getNightlyRate(), getDestinationId());
    }
}
