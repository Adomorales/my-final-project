package com.techelevator.custom.model;

import java.time.LocalDate;
import java.util.Objects;

public class Destination {

    private int destinationId;
    private String city;
    private String country;

    public Destination (){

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
        if (!(o instanceof Destination that)) return false;
        return getDestinationId() == that.getDestinationId() && Objects.equals(getCity(), that.getCity()) && Objects.equals(getCountry(), that.getCountry());
    }
}
