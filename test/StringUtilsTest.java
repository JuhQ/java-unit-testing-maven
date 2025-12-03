import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class StringUtilsTest {
    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void testEmpty(String value) {
        assertEquals(true, StringUtils.isEmpty(value));
    }
}
