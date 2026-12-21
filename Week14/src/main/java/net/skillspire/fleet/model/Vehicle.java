package net.skillspire.fleet.model;

// From Week 12 Fleet Manager Part C.
public abstract class Vehicle {
    private String id;
    private String brand;
    private int year;

    Vehicle(String id, String brand, int year) {
        this.id = id;
        this.brand = brand;
        this.year = year;
    }

    public String getId() {
        return id;
    }

    public String getBrand() {
        return brand;
    }

    public int getYear() {
        return year;
    }

    public abstract int dailyRate();

    @Override
    public String toString() {
        return id + " " + year + " " + brand;
    }
}
