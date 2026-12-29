package net.skillspire.fleet.util;

import net.skillspire.fleet.model.VehicleEntity;
import net.skillspire.fleet.repository.VehicleRepository;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class FleetSeederTest {
    @Test void seedsFourVehiclesWithExpectedRates() {
        var repository = mock(VehicleRepository.class);
        new FleetSeeder(repository).run();
        var rows = ArgumentCaptor.forClass(VehicleEntity.class);
        verify(repository, times(4)).save(rows.capture());
        assertEquals(360, rows.getAllValues().stream().mapToInt(VehicleEntity::getDailyRate).sum());
    }
}
