package ru.aston.validation;

import org.junit.jupiter.api.Test;
import ru.aston.exception.ValidationException;
import ru.aston.model.User;

import static org.junit.jupiter.api.Assertions.*;

class UserValidatorTest {

    @Test
    void parseAge_ValidString_ReturnsParsedInt() {
        assertEquals(14, UserValidator.parseAge("14"));
        assertEquals(25, UserValidator.parseAge("  25  "));
        assertEquals(100, UserValidator.parseAge("100"));
    }

    @Test
    void parseAge_InvalidOrOutOfRange_ThrowsValidationException() {
        assertThrows(ValidationException.class, () -> UserValidator.parseAge(null));
        assertThrows(ValidationException.class, () -> UserValidator.parseAge("   "));
        assertThrows(ValidationException.class, () -> UserValidator.parseAge("abc"));
        assertThrows(ValidationException.class, () -> UserValidator.parseAge("13"));
        assertThrows(ValidationException.class, () -> UserValidator.parseAge("101"));
    }

    @Test
    void validateAge_ValidRange_DoesNotThrow() {
        assertDoesNotThrow(() -> UserValidator.validateAge(14));
        assertDoesNotThrow(() -> UserValidator.validateAge(50));
        assertDoesNotThrow(() -> UserValidator.validateAge(100));
    }

    @Test
    void validateAge_OutOfRange_ThrowsValidationException() {
        assertThrows(ValidationException.class, () -> UserValidatorTestHelper.validateInvalidAge(13));
        assertThrows(ValidationException.class, () -> UserValidatorTestHelper.validateInvalidAge(101));
    }

    @Test
    void normalizeName_ValidName_TrimsAndReturns() {
        assertEquals("Артём", UserValidator.normalizeName("  Артём  "));
    }

    @Test
    void normalizeName_InvalidName_ThrowsValidationException() {
        assertThrows(ValidationException.class, () -> UserValidator.normalizeName(null));
        assertThrows(ValidationException.class, () -> UserValidator.normalizeName("   "));
        assertThrows(ValidationException.class, () -> UserValidator.normalizeName("А"));
        assertThrows(ValidationException.class, () -> UserValidator.normalizeName("А".repeat(51)));
    }

    @Test
    void normalizeEmail_ValidEmail_TrimsAndReturns() {
        assertEquals("artem@mail.ru", UserValidator.normalizeEmail("  artem@mail.ru  "));
    }

    @Test
    void normalizeEmail_InvalidEmail_ThrowsValidationException() {
        assertThrows(ValidationException.class, () -> UserValidator.normalizeEmail(null));
        assertThrows(ValidationException.class, () -> UserValidator.normalizeEmail("   "));
        assertThrows(ValidationException.class, () -> UserValidator.normalizeEmail("artem-mail.ru"));
        assertThrows(ValidationException.class, () -> UserValidator.normalizeEmail("artem@"));
    }

    @Test
    void validate_NullUser_ThrowsValidationException() {
        assertThrows(ValidationException.class, () -> UserValidator.validate(null));
    }

    @Test
    void validate_ValidUser_DoesNotThrow() {
        User user = new User.Builder()
                .age(25)
                .name("Артём")
                .email("artem@mail.ru")
                .build();

        assertDoesNotThrow(() -> UserValidator.validate(user));
    }

    private static class UserValidatorTestHelper {
        static void validateInvalidAge(int age) {
            UserValidator.validateAge(age);
        }
    }
}
