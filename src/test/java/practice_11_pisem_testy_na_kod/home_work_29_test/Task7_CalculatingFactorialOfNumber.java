package practice_11_pisem_testy_na_kod.home_work_29_test;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class Task7_CalculatingFactorialOfNumber {

    public int factorial(int n) {
        if (n < 0) throw new IllegalArgumentException("Negative numbers not allowed");
        return (n == 0) ? 1 : n * factorial(n - 1);
    }

    @Test
    public void userCanCheckFactorialOfZeroNumber() {
        assertEquals(1, factorial(0));
    }

    public static Stream<Arguments> smallNumberForValidateFactorial() {
        return Stream.of(
                Arguments.of(1, 1),
                Arguments.of(5, 120),
                Arguments.of(7, 5040)
        );
    }

    @ParameterizedTest
    @MethodSource("smallNumberForValidateFactorial")
    public void userCanCheckFactorialOfSmallNumber(int number, int expectedNumber) {
        int actualNumber = factorial(number);

        assertEquals(expectedNumber, actualNumber);
    }

    @Test
    public void userCanCheckFactorialExceptionOfNegativeNumber() {
        int negativeNumber = -5;
        assertThrows(IllegalArgumentException.class, () -> factorial(negativeNumber));
    }
}
