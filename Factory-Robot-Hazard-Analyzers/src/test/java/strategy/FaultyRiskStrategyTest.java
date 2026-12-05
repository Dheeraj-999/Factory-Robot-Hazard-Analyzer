package strategy;

import org.example.strategy.FaultyRiskStrategy;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class FaultyRiskStrategyTest {

    // Verifies the risk factor returned for faulty machinery.
    @Test
    void shouldReturnFaultyRiskFactor() {

        FaultyRiskStrategy strategy = new FaultyRiskStrategy();

        assertEquals(2.0, strategy.getRiskFactor(), 0.001);
    }
}
