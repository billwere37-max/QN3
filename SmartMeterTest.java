import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class SmartMeterTest {

    // test 1: loading a token re-opens a closed valve
    @Test
    public void loadingTokenReopensClosedValve() {
        SmartMeter meter = new SmartMeter("MTR002", 50);
        meter.recordConsumption(2); // 2 litres x 50 UGX = 100, more than balance -> closes valve
        assertFalse("valve should be closed after credit runs out", meter.isValveOpen());

        meter.loadToken(500);
        assertTrue("valve should re-open once a token is loaded", meter.isValveOpen());
    }

    // test 2: consuming beyond available credit closes the valve
    @Test
    public void consumptionBeyondCreditClosesValve() {
        SmartMeter meter = new SmartMeter("MTR003", 100);
        meter.recordConsumption(5); // 5 litres x 50 UGX = 250, more than 100 balance
        assertFalse("valve should close when consumption exceeds credit", meter.isValveOpen());
    }
}
