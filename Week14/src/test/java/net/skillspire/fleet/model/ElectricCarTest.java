package net.skillspire.fleet.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class ElectricCarTest {
    @Test void includesElectricSurcharge() {
        assertEquals(75, new ElectricCar("E-401", "Tesla", 2024, 5, 500).dailyRate());
    }
}
