package com.techelevator.custom.Dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.Objects;

public class VehicleDto {
    private int vehicleId;
    @NotBlank
    private String type;
    @NotBlank
    private String agency;
    @NotNull
    private double dailyRate;
    private int destinationId;

    public VehicleDto() {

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
        if (!(o instanceof VehicleDto vehicleDto)) return false;
        return getVehicleId() == vehicleDto.getVehicleId() && getDestinationId() == vehicleDto.getDestinationId() && Objects.equals(getType(), vehicleDto.getType()) && Objects.equals(getAgency(), vehicleDto.getAgency()) && Objects.equals(getDailyRate(), vehicleDto.getDailyRate());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getVehicleId(), getType(), getAgency(), getDailyRate(), getDestinationId());
    }
}
