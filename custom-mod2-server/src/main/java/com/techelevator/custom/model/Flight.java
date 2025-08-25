package com.techelevator.custom.model;

import java.time.LocalTime;
import java.util.Objects;

public class Flight {

    private int flightId;
    private String airline;
    private LocalTime departureTime;
    private LocalTime arrivalTime;
    private double coachPrice;
    private double firstClassPrice;
    private int destinationId;

    public Flight() {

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
        if (!(o instanceof Flight flight)) return false;
        return getFlightId() == flight.getFlightId() && Double.compare(getCoachPrice(), flight.getCoachPrice()) == 0 && Double.compare(getFirstClassPrice(), flight.getFirstClassPrice()) == 0 && getDestinationId() == flight.getDestinationId() && Objects.equals(getAirline(), flight.getAirline()) && Objects.equals(getDepartureTime(), flight.getDepartureTime()) && Objects.equals(getArrivalTime(), flight.getArrivalTime());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getFlightId(), getAirline(), getDepartureTime(), getArrivalTime(), getCoachPrice(), getFirstClassPrice(), getDestinationId());
    }
}
