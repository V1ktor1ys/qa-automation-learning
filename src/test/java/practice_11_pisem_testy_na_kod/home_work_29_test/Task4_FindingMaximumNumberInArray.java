package practice_11_pisem_testy_na_kod.home_work_29_test;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.Arrays;
import java.util.NoSuchElementException;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class Task4_FindingMaximumNumberInArray {

    public int findMax(int[] numbers) {
        return Arrays.stream(numbers).max().orElseThrow();
    }

    public static Stream<Arguments> arrayForValidatingFindMax() {
        return Stream.of(
                Arguments.of(new int[]{3, 5, 7, 2}, 7),
                Arguments.of(new int[]{9}, 9)
        );
    }

    @ParameterizedTest
    @MethodSource("arrayForValidatingFindMax")
    public void userCanCheckMaximumNumberInArrayWithPositiveNumbers(int[] initialArray, int expectedResult) {
        int actualResult = findMax(initialArray);

        assertEquals(expectedResult, actualResult);
    }

    @Test
    public void userCanCheckMaximumNumberInArrayWithNegativeNumbers() {
        int[] initialArray = new int[]{-3, -5, -1, -7};
        int actualResult = findMax(initialArray);

        assertEquals(-1, actualResult);
    }

    @Test
    public void userCanCheckExceptionInEmptyArray() {
        int[] initialArray = new int[]{};

        assertThrows(NoSuchElementException.class, () -> findMax(initialArray));
    }
}
