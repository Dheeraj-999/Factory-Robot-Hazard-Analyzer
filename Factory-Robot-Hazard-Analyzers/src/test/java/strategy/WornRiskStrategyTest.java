package strategy;

import org.example.strategy.WornRiskStrategy;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class WornRiskStrategyTest {

    // Verifies the risk factor returned for worn machinery.
    @Test
    void shouldReturnWornRiskFactor() {

        WornRiskStrategy strategy = new WornRiskStrategy();

        assertEquals(1.3, strategy.getRiskFactor(), 0.001);
    }
}
