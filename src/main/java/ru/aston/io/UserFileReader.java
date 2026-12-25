package ru.aston.io;

import java.nio.file.Path;
import ru.aston.exception.DataLoadException;
import ru.aston.model.User;
import ru.aston.validation.UserValidator;

/// Чтение и валидация входного JSON-файла с пользователями через Gson.

public class UserFileReader {

    /**
     * Читает JSON-файл, пропускает невалидные записи с предупреждениями и возвращает
     * первые {@code requiredLength} валидных записей.
     *
     * @param filePath путь к входному JSON-файлу
     * @param requiredLength требуемая длина коллекции (1..10 000)
     * @return загруженная коллекция и предупреждения
     */
    public LoadResult read(Path filePath, int requiredLength) {
        throw new UnsupportedOperationException("Не реализовано");
    }
}
