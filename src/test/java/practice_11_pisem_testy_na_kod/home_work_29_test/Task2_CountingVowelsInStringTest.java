package practice_11_pisem_testy_na_kod.home_work_29_test;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class Task2_CountingVowelsInStringTest {

    public int countVowels(String input) {
        if (input == null) {
            throw new IllegalArgumentException("Input cannot be null");
        }
        return (int) input.toLowerCase().chars()
                .filter(c -> "aeiou".indexOf(c) != -1)
                .count();
    }

    public static Stream<Arguments> stringForValidatingVowelsInString() {
        return Stream.of(
                Arguments.of("hello", 2),
                Arguments.of("java", 2),
                Arguments.of("AEIOU", 5),
                Arguments.of("", 0)
        );
    }

    @ParameterizedTest
    @MethodSource("stringForValidatingVowelsInString")
    public void userCanCheckAmountOfVowelsInString(String initialString, int expectedResult) {
        int actualResult = countVowels(initialString);

        assertEquals(expectedResult, actualResult);
    }

    @Test
    public void userCannotCheckAmountOfVowelsWhenInputIsNull() {
        assertThrows(IllegalArgumentException.class, () -> countVowels(null));
    }

    @Test
    public void userCanCheckThatStringHasNoVowels() {
        assertEquals(0, countVowels("WRTPD"));
    }
}
