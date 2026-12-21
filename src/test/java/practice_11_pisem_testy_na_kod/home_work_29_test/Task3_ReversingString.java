package practice_11_pisem_testy_na_kod.home_work_29_test;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

public class Task3_ReversingString {

    public String reverse(String input) {
        if (input == null) return null;
        return new StringBuilder(input).reverse().toString();
    }

    public static Stream<Arguments> stringForValidatingReverse() {
        return Stream.of(
                Arguments.of("hello", "olleh"),
                Arguments.of("ab", "ba"),
                Arguments.of("x", "x"),
                Arguments.of("", "")
        );
    }

    @ParameterizedTest
    @MethodSource("stringForValidatingReverse")
    public void userCanCheckValidStringIsReversed(String initialString, String reversedString) {
        String actualResult = reverse(initialString);

        assertEquals(reversedString, actualResult);
    }

    @Test
    public void userCanCheckReverseReturnsNullWhenInputIsNull() {
        String actualResult = reverse(null);

        assertNull(actualResult);
    }
}
