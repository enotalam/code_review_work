import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    private final Calculator calculator = new Calculator();

    @Test
    void add() {
        assertEquals(5, calculator.add(2, 3));
        assertEquals(-1, calculator.add(2, -3));
        assertEquals(0, calculator.add(0, 0));
    }

    @Test
    void dif() {
        assertEquals(-1, calculator.dif(2, 3));
        assertEquals(5, calculator.dif(2, -3));
        assertEquals(0, calculator.dif(7, 7));
    }

    @Test
    void div() {
        assertEquals(2, calculator.div(6, 3));
        assertEquals(-2, calculator.div(6, -3));
        assertThrows(IllegalArgumentException.class, () -> calculator.div(1, 0));
    }

    @Test
    void times() {
        assertEquals(6, calculator.times(2, 3));
        assertEquals(-6, calculator.times(2, -3));
        assertEquals(0, calculator.times(0, 5));
    }

    @Test
    void solver() {
        // (10 - 4) * 5 + 30 / 6 = 30 + 5 = 35
        assertEquals(35, calculator.solver());
    }
}