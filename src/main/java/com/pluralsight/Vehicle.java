package com.pluralsight;

public class Vehicle {
    private final String color;
    private final int numberOfPassengers;
    private final int cargoCapacity;
    private final int fuelCapacity;


    public Vehicle(int fuelCapacity, int cargoCapacity, int numberOfPassengers, String color) {
        this.fuelCapacity = fuelCapacity;
        this.cargoCapacity = cargoCapacity;
        this.numberOfPassengers = numberOfPassengers;
        this.color = color;
    }

    public String getColor() {
        return color;
    }

    public int getFuelCapacity() {
        return fuelCapacity;
    }

    public int getCargoCapacity() {
        return cargoCapacity;
    }

    public int getNumberOfPassengers() {
        return numberOfPassengers;
    }

    @Override
    public String toString() {
        return String.format("""
                Vehicle Color -> %s
                Number of passengers -> %d
                Cargo capacity -> %d
                Fuel capacity -> %d
                """, color,
                numberOfPassengers,
                cargoCapacity,
                fuelCapacity
        );
    }
}
