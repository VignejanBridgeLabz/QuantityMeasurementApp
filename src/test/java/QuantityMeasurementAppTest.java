import org.example.QuantityMeasurementApp;
import  org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class QuantityMeasurementAppTest {

    @Test
    public void testFeetEquality_SameValue() {
        QuantityMeasurementApp.Feet feet1 = new QuantityMeasurementApp.Feet(1.0);
        QuantityMeasurementApp.Feet feet2= new QuantityMeasurementApp.Feet(1.0);

        assertTrue(feet1.equals(feet2));
    }

    @Test
    public void testFeetEquality_DifferentValue() {
        QuantityMeasurementApp.Feet feet1 = new QuantityMeasurementApp.Feet(1.0);
        QuantityMeasurementApp.Feet feet2= new QuantityMeasurementApp.Feet(2.0);

        assertFalse(feet1.equals(feet2));
    }

    @Test
    public void testQuantityEquality_NullComparison() {
        QuantityMeasurementApp.Feet feet1 = new QuantityMeasurementApp.Feet(1.0);
        assertFalse(feet1.equals(null));
    }

    @Test
    public void testQuantityEquality_NonNumericInput() {
       QuantityMeasurementApp.Feet feet1 = new QuantityMeasurementApp.Feet(1.0);
       String nonNumericInput = "1";
       assertFalse(feet1.equals(nonNumericInput));
    }

    @Test
    public void testQuantityEquality_SameReference() {
        QuantityMeasurementApp.Feet feet1 = new QuantityMeasurementApp.Feet(1.0);
        QuantityMeasurementApp.Feet feet2= feet1;
        assertTrue(feet1.equals(feet2));
    }

    @Test
    public void testInchesEquality_SameValue() {

        assertTrue(
                QuantityMeasurementApp.demonstrateInchesEquality(1.0, 1.0)
        );
    }

    @Test
    public void testInchesEquality_DifferentValue() {

        assertFalse(
                QuantityMeasurementApp.demonstrateInchesEquality(1.0, 2.0)
        );
    }

    @Test
    public void testInchesEquality_NullComparison() {

        QuantityMeasurementApp.Inches inches =
                new QuantityMeasurementApp.Inches(1.0);

        assertFalse(inches.equals(null));
    }

    @Test
    public void testInchesEquality_NonNumericInput() {

        QuantityMeasurementApp.Inches inches =
                new QuantityMeasurementApp.Inches(1.0);

        String value = "ABC";

        assertFalse(inches.equals(value));
    }

    @Test
    public void testInchesEquality_SameReference() {

        QuantityMeasurementApp.Inches inches =
                new QuantityMeasurementApp.Inches(1.0);

        assertTrue(inches.equals(inches));
    }
}
