package com.techelevator.custom.model;

import java.util.Objects;

public class Vehicle {

    private int vehicleId;
    private String type;
    private String agency;
    private double dailyRate;
    private int destinationId;

    public Vehicle() {

    }

    public int getVehicleId() {
        return vehicleId;
    }

    public void setVehicleId(int vehicleId) {
        this.vehicleId = vehicleId;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getAgency() {
        return agency;
    }

    public void setAgency(String agency) {
        this.agency = agency;
    }

    public double getDailyRate() {
        return dailyRate;
    }

    public void setDailyRate(double dailyRate) {
        this.dailyRate = dailyRate;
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
        if (!(o instanceof Vehicle vehicle)) return false;
        return getVehicleId() == vehicle.getVehicleId() && getDestinationId() == vehicle.getDestinationId() && Objects.equals(getType(), vehicle.getType()) && Objects.equals(getAgency(), vehicle.getAgency()) && Objects.equals(getDailyRate(), vehicle.getDailyRate());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getVehicleId(), getType(), getAgency(), getDailyRate(), getDestinationId());
    }
}
