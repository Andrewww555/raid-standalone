package org.example.homework.raid.vehicle;

public abstract class Vehicle implements Cloneable {
    private final String plateNumber;
    private final String color;
    private final int horsepower;
    private final double fuel;

    protected Vehicle(String plateNumber, String color, int horsepower, double fuel) {
        this.plateNumber = plateNumber;
        this.color = color;
        this.horsepower = horsepower;
        this.fuel = fuel;
    }

    public String getPlateNumber() { return plateNumber; }
    public String getColor() { return color; }
    public int getHorsepower() { return horsepower; }
    public double getFuel() { return fuel; }

    @Override
    public Vehicle clone() {
        try { return (Vehicle) super.clone(); }
        catch (CloneNotSupportedException e) { throw new AssertionError(e); }
    }
}


