import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    void shouldReturnTrueWithEvenValues() {
        assertEquals(true, Main.isEven(2));
        assertTrue(Main.isEven(0));
        assertTrue(Main.isEven(10));
        assertTrue(Main.isEven(12));
    }

    @Test
    @DisplayName("Should return false on odd values")
    void sdrxcftrvgyh() {
        assertFalse(Main.isEven(3));
        assertFalse(Main.isEven(5));
        assertFalse(Main.isEven(19));
    }
}
