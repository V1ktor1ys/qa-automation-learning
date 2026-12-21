package practice_11_pisem_testy_na_kod.home_work_29_test;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class Task5_CheckingWhetherYearIsLeapYear {

    public boolean isLeapYear(int year) {
        return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
    }

    @ParameterizedTest
    @ValueSource(ints = {1989, 2001, 2011, 2025})
    public void userCanCheckRegularYearIsNotLeapYear(int year) {
        assertFalse(isLeapYear(year));
    }

    @ParameterizedTest
    @ValueSource(ints = {2020, 2000, 1600})
    public void userCanCheckLeapYearIsLeapYear(int year) {
        assertTrue(isLeapYear(year));
    }

    @ParameterizedTest
    @ValueSource(ints = {1900, 2100})
    public void userCanCheckYearDivisibleBy100ButNotBy400IsNotLeapYear(int year) {
        assertFalse(isLeapYear(year));
    }
}
