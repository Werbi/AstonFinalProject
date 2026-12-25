package ru.aston.exception;

/// Исключение при нарушении правил валидации данных пользователя.

public class ValidationException extends RuntimeException {

    /// Создаёт исключение с описанием ошибки валидации.
    public ValidationException(String message) {
        super(message);
    }

    ///Создаёт исключение с описанием и причиной ошибки валидации.
    public ValidationException(String message, Throwable cause) {
        super(message, cause);
    }
}
