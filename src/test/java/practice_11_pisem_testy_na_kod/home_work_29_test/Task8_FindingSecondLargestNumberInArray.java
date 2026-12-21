package practice_11_pisem_testy_na_kod.home_work_29_test;

import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class Task8_FindingSecondLargestNumberInArray {

    public int findSecondMax(int[] numbers) {
        return Arrays.stream(numbers).distinct().sorted().skip(numbers.length - 2).findFirst().orElseThrow();
    }

    @Test
    public void userCanFindSecondLargestNumberInRegularArray() {
        int[] initialArray = new int[]{1, 10, 25, 13, 21};
        int expectedResult = 21;
        int actualResult = findSecondMax(initialArray);

        assertEquals(expectedResult, actualResult);
    }

    @Test
    public void userCanFindSecondLargestNumberInArrayWithIdenticalNumbers() {
        int[] initialArray = new int[]{10, 20, 10, 20, 5};
        int expectedResult = 10;
        int actualResult = findSecondMax(initialArray);

        assertEquals(expectedResult, actualResult);
    }

    @Test
    public void userCanCheckFindSecondMaxExceptionForArrayWithSingleElement() {
        int[] initialArray = new int[]{10};

        assertThrows(IllegalArgumentException.class, () -> findSecondMax(initialArray));
    }
}
