import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;

public class CalculatorTest {


    @Test
    void testCalc() {
        assertEquals(new Calculator(), new Calculator());
    }

    @Test
    void testAdd() {
        Calculator calculator = new Calculator();

        calculator.add(1);

        assertEquals(1, calculator.getResult());
    }

    @Test
    void testAdd2() {
        Calculator calculator = new Calculator();

        calculator.add(1);
        calculator.add(1);

        assertEquals(2, calculator.getResult());
    }

    @Test
    void testMultiplyZero() {
        Calculator calculator = new Calculator();

        calculator.multiply(2);

        assertEquals(0, calculator.getResult());
    }

    @Test
    void testMultiply() {
        Calculator calculator = new Calculator();

        calculator.add(1);
        calculator.multiply(2);

        assertEquals(2, calculator.getResult());
    }

    @Test
    void testMultiplyBy10() {
        Calculator calculator = new Calculator();

        calculator.add(1);
        calculator.multiply(10);

        assertEquals(10, calculator.getResult());
    }

    @Test
    void testClear() {
        Calculator calculator = new Calculator();

        calculator.add(1);
        calculator.multiply(2);

        assertEquals(2, calculator.getResult());

        calculator.clear();

        assertEquals(0, calculator.getResult());
    }

}
