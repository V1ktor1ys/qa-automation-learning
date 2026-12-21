package practice_11_pisem_testy_na_kod;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

public class IsPalindromeTest extends StringProcessorTest{
    /**
     * Тесты для проверки, является ли палиндромом:
     *   позитивные кейсы:
     *   - четное кол-во: "abba" -> true
     *   - нечетное кол-во: "hah" -> true
     *   негативные кейсы:
     *   - "john" -> false
     *   corner cases:
     *   - "a" -> true
     *   - "" -> true
     *   - null -> IllegalArgumentException
     */

    @ParameterizedTest
    @ValueSource(strings = {
            // Positive cases
            "abba", "hah",
            // Corner cases
            "a", ""})

    public void userCanCheckIfValidStringIsPalindrome(String initialString) {

        boolean actualResult = stringProcessor.isPalindrome(initialString);

        assertTrue(actualResult, "String is not a palindrome");
    }

    @Test
    public void userCanCheckIfValidStringIsNotPalindrome() {

        String initialString = "john";

        boolean actualResult = stringProcessor.isPalindrome(initialString);

        assertFalse(actualResult, "String is a palindrome");
    }

    @Test
    public void userCannotCheckIfNullStringIsPalindrome() {
        assertThrows(IllegalArgumentException.class, () -> {
            stringProcessor.reverse(null);
        }, "Checking if Null string is palindrome should lead to IllegalArgumentException");
    }
}
