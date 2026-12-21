package practice_11_pisem_testy_na_kod.home_work_29_test;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class Task9_CountingWordsInString {

    public int countWords(String sentence) {
        return sentence.trim().isEmpty() ? 0 : sentence.split("\\s+").length;
    }

    @Test
    public void userCanCountWordsInEmptyString() {
        String initialString = "";
        int expectedResult = 0;
        int actualResult = countWords(initialString);

        assertEquals(expectedResult, actualResult);
    }

    @Test
    public void userCanCheckCountWordsExceptionWhenInputIsNull() {
        String initialString = null;

        assertThrows(NullPointerException.class, () -> countWords(initialString));
    }

    @Test
    public void userCanCountWordsInStringWithMultipleSpaces() {
        String initialString = "  ";
        int expectedResult = 0;
        int actualResult = countWords(initialString);

        assertEquals(expectedResult, actualResult);
    }
}
