package practice_11_pisem_testy_na_kod.home_work_29_test;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class Task6_ValidatingEmailAddress {

    public boolean isValidEmail(String email) {
        return email != null && email.matches("^[\\w.-]+@[\\w.-]+\\.\\w{2,}$");
    }

    @Test
    public void userCanCheckEmailIsValid() {
        String email = "test@example.com";

        assertTrue(isValidEmail(email));
    }

    @ParameterizedTest
    @ValueSource(strings = {"bad@.com", "no-at-symbol"})
    public void userCanCheckEmailIsNotValid(String email) {
        assertFalse(isValidEmail(email));
    }

    @Test
    public void userCanCheckNullEmailIsNotValid() {
        String email = null;

        assertFalse(isValidEmail(email));
    }
}
