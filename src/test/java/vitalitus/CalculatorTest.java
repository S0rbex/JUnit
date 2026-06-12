package vitalitus;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import java.util.stream.Stream;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assumptions.assumeTrue;
import static org.junit.jupiter.api.DynamicTest.dynamicTest;

class CalculatorTest {

    private final Calculator calculator = new Calculator();

    @Test
    @Tag("simple")
    @DisplayName("Simple addition test")
    void testAdd() {
        assertEquals(5, calculator.add(2, 3), "2 + 3 should be 5");
    }

    @ParameterizedTest
    @Tag("parameterized")
    @ValueSource(ints = {1, 5, 10, 100})
    @DisplayName("Parameterized test with 1 parameter")
    void testIsPositive(int n) {
        assertTrue(calculator.isPositive(n), n + " should be positive");
    }

    @ParameterizedTest
    @Tag("parameterized")
    @CsvSource({
            "1, 1, 2",
            "5, 5, 10",
            "10, -2, 8",
            "0, 0, 0"
    })
    @DisplayName("Parameterized test with multiple parameters")
    void testAddMultiple(int a, int b, int expected) {
        assertEquals(expected, calculator.add(a, b), a + " + " + b + " should be " + expected);
    }

    @TestFactory
    @Tag("dynamic")
    @DisplayName("Dynamic tests for subtraction")
    Stream<DynamicTest> dynamicTestsForSubtract() {
        int[][] data = new int[][]{ {10, 2, 8}, {5, 5, 0}, {0, 1, -1} };
        return Stream.of(data).map(entry -> {
            int a = entry[0];
            int b = entry[1];
            int expected = entry[2];
            return dynamicTest("Subtracting " + b + " from " + a, () -> {
                assertEquals(expected, calculator.subtract(a, b));
            });
        });
    }

    @Test
    @Tag("assumption")
    @DisplayName("Test with logical assumption")
    void testOnlyOnJava21() {
        String javaVersion = System.getProperty("java.version");
        assumeTrue(javaVersion.startsWith("21"), "Skipping test: Java version is not 21 (current: " + javaVersion + ")");
        assertEquals(4, calculator.multiply(2, 2));
    }
}
