package com.techelevator.custom.Dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalTime;
import java.util.Objects;

public class FlightDto {

    private int flightId;
    @NotBlank
    private String airline;
    @NotNull
    private LocalTime departureTime;
    @NotNull
    private LocalTime arrivalTime;
    private double coachPrice;
    private double firstClassPrice;
    private int destinationId;

    public FlightDto() {

    }
    public int getFlightId() {
        return flightId;
    }

    public void setFlightId(int flightId) {
        this.flightId = flightId;
    }
    public String getAirline() {
        return airline;
    }

    public void setAirline(String airline) {
        this.airline = airline;
    }

    public LocalTime getDepartureTime() {
        return departureTime;
    }

    public void setDepartureTime(LocalTime departureTime) {
        this.departureTime = departureTime;
    }

    public LocalTime getArrivalTime() {
        return arrivalTime;
    }

    public void setArrivalTime(LocalTime arrivalTime) {
        this.arrivalTime = arrivalTime;
    }

    public double getCoachPrice() {
        return coachPrice;
    }

    public void setCoachPrice(double coachPrice) {
        this.coachPrice = coachPrice;
    }

    public double getFirstClassPrice() {
        return firstClassPrice;
    }

    public void setFirstClassPrice(double firstClassPrice) {
        this.firstClassPrice = firstClassPrice;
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
        if (!(o instanceof FlightDto flightDto)) return false;
        return getFlightId() == flightDto.getFlightId() && Double.compare(getCoachPrice(), flightDto.getCoachPrice()) == 0 && Double.compare(getFirstClassPrice(), flightDto.getFirstClassPrice()) == 0 && getDestinationId() == flightDto.getDestinationId() && Objects.equals(getAirline(), flightDto.getAirline()) && Objects.equals(getDepartureTime(), flightDto.getDepartureTime()) && Objects.equals(getArrivalTime(), flightDto.getArrivalTime());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getFlightId(), getAirline(), getDepartureTime(), getArrivalTime(), getCoachPrice(), getFirstClassPrice(), getDestinationId());
    }
}
