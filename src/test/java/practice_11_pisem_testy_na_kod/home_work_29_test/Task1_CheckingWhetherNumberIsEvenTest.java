package practice_11_pisem_testy_na_kod.home_work_29_test;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class Task1_CheckingWhetherNumberIsEvenTest {

    public boolean isEven(int number) {
        return number % 2 == 0;
    }

    @Test
    public void userCanCheckWhetherNumberIsEven() {
        assertTrue(isEven(6));
    }

    @Test
    public void userCanCheckWhetherNumberIsOdd() {
        assertFalse(isEven(7));
    }

    @Test
    public void userCanCheckWhetherZeroIsEven() {
        assertTrue(isEven(0));
    }

    @Test
    public void userCanCheckWhetherNegativeNumberIsEven() {
        assertTrue(isEven(-6));
    }

    @Test
    public void userCanCheckWhetherNegativeNumberIsOdd() {
        assertFalse(isEven(-7));
    }
}
