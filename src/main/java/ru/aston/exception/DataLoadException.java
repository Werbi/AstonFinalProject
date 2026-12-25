package ru.aston.exception;

/// Исключение при загрузке исходных данных из источника.
public class DataLoadException extends RuntimeException {

    /// Создаёт исключение с описанием ошибки загрузки.
    public DataLoadException(String message) {
        super(message);
    }

    /// Создаёт исключение с описанием и причиной ошибки загрузки.
    public DataLoadException(String message, Throwable cause) {
        super(message, cause);
    }
}
