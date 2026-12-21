package net.skillspire.fleet.service;

import net.skillspire.fleet.repository.VehicleRepository;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class VehicleServiceTest {
    @Test void summaryUsesAggregateWithoutLoadingRows() {
        var repository = mock(VehicleRepository.class);
        var totals = mock(VehicleRepository.Totals.class);
        when(totals.getVehicles()).thenReturn(2L);
        when(totals.getAmount()).thenReturn(135L);
        when(repository.totals()).thenReturn(totals);
        var result = new VehicleService(repository).summary();
        assertEquals(2, result.getVehicleCount());
        assertEquals(135, result.getTotalDailyRate());
        verify(repository, never()).findAll();
    }
}
