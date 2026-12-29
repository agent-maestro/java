package net.skillspire.fleet.model;

// From Week 12 Fleet Manager Part C.
public class Car extends Vehicle {
    private int seats;

    public Car(String id, String brand, int year, int seats) {
        super(id, brand, year);
        this.seats = seats;
    }

    int getSeats() {
        return seats;
    }

    @Override
    public int dailyRate() {
        return 60;
    }

    @Override
    public String toString() {
        return super.toString() + ", " + seats + " seats";
    }
}
