package mn.edu.must.sqat;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CalculatorTest {

    private final Calculator calc = new Calculator();

    @Test
    @DisplayName("add: эерэг тоонууд")
    void addPositive() {
        assertEquals(5, calc.add(2, 3));
    }

    @Test
    @DisplayName("add: сөрөг тоо")
    void addNegative() {
        assertEquals(-1, calc.add(2, -3));
    }

    @Test
    @DisplayName("subtract: энгийн тохиолдол")
    void subtractBasic() {
        assertEquals(4, calc.subtract(7, 3));
    }

    @Test
    @DisplayName("subtract: үр дүн сөрөг")
    void subtractNegativeResult() {
        assertEquals(-4, calc.subtract(3, 7));
    }

    @Test
    @DisplayName("multiply: эерэг тоонууд")
    void multiplyPositive() {
        assertEquals(12, calc.multiply(3, 4));
    }

    @Test
    @DisplayName("multiply: тэгээр үржүүлэх")
    void multiplyByZero() {
        assertEquals(0, calc.multiply(8, 0));
    }

    @Test
    @DisplayName("multiply: сөрөг үржвэр")
    void multiplyNegativeResult() {
        assertEquals(-12, calc.multiply(-3, 4));
    }

    @Test
    @DisplayName("multiply: хоёр дахь тоо сөрөг")
    void multiplyNegativeSecondOperand() {
        assertEquals(-12, calc.multiply(3, -4));
    }

    @Test
    @DisplayName("divide: эерэг бүхэл хуваалт")
    void dividePositive() {
        assertEquals(5, calc.divide(10, 2));
    }

    @Test
    @DisplayName("divide: сөрөг тоог тэг рүү тайрна")
    void divideNegativeTruncatesTowardZero() {
        assertEquals(-3, calc.divide(-10, 3));
    }

    @Test
    @DisplayName("divide: сөрөг хуваагчтай үед тэг рүү тайрна")
    void divideNegativeDivisorTruncatesTowardZero() {
        assertEquals(-3, calc.divide(10, -3));
    }

    @Test
    @DisplayName("divide: тэг хуваагчийг хориглоно")
    void divideByZeroThrows() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> calc.divide(10, 0));
        assertEquals("0-д хуваах боломжгүй", exception.getMessage());
    }

    @Test
    @DisplayName("percentOf: хувь тооцоолох")
    void percentOfCalculatesPercentage() {
        assertEquals(25.0, calc.percentOf(50, 200));
    }

    @Test
    @DisplayName("percentOf: тэг хуваагч")
    void percentOfZeroDivisorReturnsZero() {
        assertEquals(0.0, calc.percentOf(50, 0));
    }
}
