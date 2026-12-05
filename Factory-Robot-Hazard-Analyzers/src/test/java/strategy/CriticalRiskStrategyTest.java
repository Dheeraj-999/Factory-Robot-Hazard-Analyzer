package strategy;

import org.example.strategy.CriticalRiskStrategy;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CriticalRiskStrategyTest {

    // Verifies the risk factor returned for critical machinery.
    @Test
    void shouldReturnCriticalRiskFactor() {

        CriticalRiskStrategy strategy = new CriticalRiskStrategy();

        assertEquals(3.0, strategy.getRiskFactor(), 0.001);
    }
}
