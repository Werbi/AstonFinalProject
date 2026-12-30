package ru.aston.validation;

import ru.aston.exception.ValidationException;
import ru.aston.model.User;

import java.util.regex.Pattern;

public final class UserValidator {

    private static final int MIN_AGE = 14;
    private static final int MAX_AGE = 100;
    private static final int MIN_NAME_LENGTH = 2;
    private static final int MAX_NAME_LENGTH = 50;
    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");

    private UserValidator() {
        throw new UnsupportedOperationException("Утилитный класс не предназначен для создания экземпляров");
    }

    /// Разбирает строку с возрастом, проверяет диапазон 14..100 и возвращает число.
    public static int parseAge(String rawAge) {
        if (rawAge == null || rawAge.isBlank()) {
            throw new ValidationException("Возраст не может быть пустым");
        }
        int age;
        try {
            age = Integer.parseInt(rawAge.trim());
        } catch (NumberFormatException e) {
            throw new ValidationException("Возраст должен быть целым числом: " + rawAge, e);
        }
        validateAge(age);
        return age;
    }

    /// Проверяет возраст, уже представленный числом.
    public static void validateAge(int age) {
        if (age < MIN_AGE || age > MAX_AGE) {
            throw new ValidationException(
                    "Возраст должен быть в диапазоне от " + MIN_AGE + " до " + MAX_AGE + " лет"
            );
        }
    }

    /// Обрезает пробелы по краям, проверяет имя и возвращает нормализованное значение.
    public static String normalizeName(String rawName) {
        if (rawName == null || rawName.isBlank()) {
            throw new ValidationException("Имя пользователя не может быть пустым");
        }
        String normalized = rawName.trim();
        if (normalized.length() < MIN_NAME_LENGTH || normalized.length() > MAX_NAME_LENGTH) {
            throw new ValidationException(
                    "Имя должно содержать от " + MIN_NAME_LENGTH + " до " + MAX_NAME_LENGTH + " символов"
            );
        }
        return normalized;
    }

    /// Обрезает пробелы по краям, проверяет email и возвращает нормализованное значение.
    public static String normalizeEmail(String rawEmail) {
        if (rawEmail == null || rawEmail.isBlank()) {
            throw new ValidationException("Email не может быть пустым");
        }
        String normalized = rawEmail.trim();
        if (!EMAIL_PATTERN.matcher(normalized).matches()) {
            throw new ValidationException("Некорректный формат email: " + normalized);
        }
        return normalized;
    }

    /// Проверяет готовый объект пользователя по всем полям.
    public static void validate(User user) {
        if (user == null) {
            throw new ValidationException("Пользователь не может быть null");
        }
        validateAge(user.getAge());
        normalizeName(user.getName());
        normalizeEmail(user.getEmail());
    }
}
