package net.skillspire.fleet.model;

// From Week 12 Fleet Manager Part C.
public class ElectricCar extends Car implements Chargeable {
    private int rangeKm;
    private Battery battery;

    public ElectricCar(String id, String brand, int year, int seats, int rangeKm) {
        super(id, brand, year, seats);
        this.rangeKm = rangeKm;
        battery = new Battery();
    }

    int getRangeKm() {
        return rangeKm;
    }

    @Override
    public int dailyRate() {
        return super.dailyRate() + 15;
    }

    @Override
    public int getBatteryPercent() {
        return battery.getPercent();
    }

    @Override
    public void charge(int percent) {
        battery.charge(percent);
    }

    @Override
    public String toString() {
        return super.toString() + ", " + rangeKm + " km range";
    }
}
