package ru.aston.validation;

import ru.aston.exception.ValidationException;
import ru.aston.model.User;

/// Единые правила валидации и нормализации данных пользователя.

public final class UserValidator {

    private UserValidator() {
        throw new UnsupportedOperationException("Не реализовано");
    }

    /// Разбирает строку с возрастом, проверяет диапазон 14..100 и возвращает число.
    public static int parseAge(String rawAge) {
        throw new UnsupportedOperationException("Не реализовано");
    }

    /// Проверяет возраст, уже представленный числом.
    public static void validateAge(int age) {
        throw new UnsupportedOperationException("Не реализовано");
    }

    /// Обрезает пробелы по краям, проверяет имя и возвращает нормализованное значение.
    public static String normalizeName(String rawName) {
        throw new UnsupportedOperationException("Не реализовано");
    }

    /// Обрезает пробелы по краям, проверяет email и возвращает нормализованное значение.
    public static String normalizeEmail(String rawEmail) {
        throw new UnsupportedOperationException("Не реализовано");
    }

    /// Проверяет готовый объект пользователя по всем полям.
    public static void validate(User user) {
        throw new UnsupportedOperationException("Не реализовано");
    }
}
