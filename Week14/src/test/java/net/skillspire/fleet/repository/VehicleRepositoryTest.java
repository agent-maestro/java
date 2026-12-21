package net.skillspire.fleet.repository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import static org.junit.jupiter.api.Assertions.assertEquals;

@DataJpaTest(properties = "spring.datasource.url=jdbc:h2:mem:repository_test;NON_KEYWORDS=YEAR")
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class VehicleRepositoryTest {
    @Autowired VehicleRepository repository;

    @Test void emptyFleetHasZeroTotals() {
        repository.deleteAll();
        var totals = repository.totals();
        assertEquals(0L, totals.getVehicles());
        assertEquals(0L, totals.getAmount());
    }
}
