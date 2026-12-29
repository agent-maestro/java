package net.skillspire.fleet.model;

// From Week 12 Fleet Manager Part C.
public class Truck extends Vehicle {
    private int payloadTons;

    public Truck(String id, String brand, int year, int payloadTons) {
        super(id, brand, year);
        this.payloadTons = payloadTons;
    }

    int getPayloadTons() {
        return payloadTons;
    }

    @Override
    public int dailyRate() {
        return 80 + 10 * payloadTons;
    }

    @Override
    public String toString() {
        return super.toString() + ", " + payloadTons + " t payload";
    }
}
