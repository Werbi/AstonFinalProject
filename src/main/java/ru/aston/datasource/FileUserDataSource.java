package ru.aston.datasource;

import java.nio.file.Path;

import ru.aston.io.LoadResult;
import ru.aston.model.DataSourceType;

/// Источник данных: загрузка пользователей из JSON-файла через Gson.

public class FileUserDataSource implements UserDataSource {

    /// Путь к файлу по умолчанию.
    public static final Path DEFAULT_FILE_PATH = Path.of("data", "input", "users.json");

    /// Создаёт источник, использующий путь по умолчанию.
    public FileUserDataSource() {
        throw new UnsupportedOperationException("Не реализовано");
    }

    /// Создаёт источник для указанного файла.
    public FileUserDataSource(Path filePath) {
        throw new UnsupportedOperationException("Не реализовано");
    }

    @Override
    public DataSourceType getType() {
        throw new UnsupportedOperationException("Не реализовано");
    }

    @Override
    public LoadResult load(int length) {
        throw new UnsupportedOperationException("Не реализовано");
    }
}
