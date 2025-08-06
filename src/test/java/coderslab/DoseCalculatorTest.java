package coderslab;

import org.junit.jupiter.api.Test;

import static coderslab.DoseCalculator.*;
import static org.junit.jupiter.api.Assertions.*;

public class DoseCalculatorTest {

    private final double DELTA = 0.001;

    @Test
    public void testCalculateYoungDose() {
        double adultDose = 200.0;
        double childAge = 6.0;

        double result = calculateYoungDose(adultDose, childAge);

        // Oczekiwany wynik: 50 * (1 / (1 + 12)) ≈ 4.166
        assertEquals(66.667, result, DELTA);
    }

    @Test
    public void testCalculateClarckDose() {
        double adultDose = 200.0;
        double childWeight = 22.0;
        double result = calculateClarkDose(adultDose, childWeight);
        assertEquals(64.706, result, DELTA);


    }

    @Test
    public void testCalculateFriedDose() {
        double adultDose = 200.0;
        double childAge = 6.0;
        double result = calculateFriedDose(adultDose, childAge);
        assertEquals(96.0, result, DELTA);
    }

}