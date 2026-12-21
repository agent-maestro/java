package net.skillspire.fleet.model;

// From Week 12 Fleet Manager Part C.
interface Chargeable {
    int getBatteryPercent();
    void charge(int percent);
}
