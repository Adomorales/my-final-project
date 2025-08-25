package com.techelevator.custom.Dto;

import jakarta.validation.constraints.NotBlank;

import java.util.Objects;

public class DestinationDto {
    private int destinationId;
    @NotBlank
    private String city;
    @NotBlank
    private String country;

    public DestinationDto(){

    }

    public int getDestinationId() {
        return destinationId;
    }

    public void setDestinationId(int destinationId) {
        this.destinationId = destinationId;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof DestinationDto that)) return false;
        return getDestinationId() == that.getDestinationId() && Objects.equals(getCity(), that.getCity()) && Objects.equals(getCountry(), that.getCountry());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getDestinationId(), getCity(), getCountry());
    }
}
