package practice_11_pisem_testy_na_kod.home_work_29_test;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class Task10_ValidatingPhoneNumber {

    public boolean isValidPhoneNumber(String phone) {
        return phone.matches("\\+\\d{1,3} \\d{10}");
    }

    @ParameterizedTest
    @ValueSource(strings = {"+1 1234567890", "+3 0987654321"})
    public void userCanCheckPhoneNumberIsValid(String initialNumber) {
        assertTrue(isValidPhoneNumber(initialNumber));
    }

    @ParameterizedTest
    @ValueSource(strings = {"12345", "invalid"})
    public void userCanCheckPhoneNumberIsNotValid(String initialNumber) {
        assertFalse(isValidPhoneNumber(initialNumber));
    }
}
