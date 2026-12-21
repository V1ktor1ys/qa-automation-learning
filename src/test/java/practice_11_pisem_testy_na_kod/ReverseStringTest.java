package practice_11_pisem_testy_na_kod;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@DisplayName("Class StringProcessor, method reverse")
public class ReverseStringTest extends StringProcessorTest{
    /**
     * Тесты для переворота строки:
     *  happy path: "viktor" -> "rotkiv"
     *  corner cases:
     *        "" -> ""
     *        "a" -> "a"
     *        null -> IllegalArgument Exception
     */

    public static Stream<Arguments> validStringsToReverse() {
        return Stream.of(
                // happy path: "viktor" -> "rotkiv"
                Arguments.of("viktor", "rotkiv"),
                // corner cases: "" -> ""
                Arguments.of("", ""),
                // corner cases: "a" -> "a"
                Arguments.of("a", "a")
        );
    }

    @ParameterizedTest
    @MethodSource("validStringsToReverse")
    public void userCanReverseValidString(String initialString, String expectedString) {
        String reversedString = stringProcessor.reverse(initialString);

        assertEquals(expectedString, reversedString, "String is reversed incorrectly!!!");
    }

    @Test
    public void userCannotReverseNullString() {
        assertThrows(IllegalArgumentException.class, () -> {
            stringProcessor.reverse(null);
        });
    }
}
