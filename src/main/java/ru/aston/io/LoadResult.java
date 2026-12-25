package ru.aston.io;

import java.util.List;
import ru.aston.model.User;

/// Результат загрузки исходных данных.
public record LoadResult(List<User> users, List<String> warnings) {

    /// Проверяет аргументы и сохраняет неизменяемые копии списков.
    public LoadResult {
        throw new UnsupportedOperationException("Не реализовано");
    }
}
