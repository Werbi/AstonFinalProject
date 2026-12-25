package ru.aston.datasource;

import java.io.PrintStream;
import java.util.Scanner;

import ru.aston.io.LoadResult;
import ru.aston.model.DataSourceType;

/// Источник данных: ручной ввод пользователей с валидацией каждого поля.

public class ManualUserDataSource implements UserDataSource {

    /// Создаёт источник ручного ввода.

    public ManualUserDataSource(Scanner scanner, PrintStream out) {
        throw new UnsupportedOperationException("Не реализовано");
    }

    @Override
    public DataSourceType getType() {
        throw new UnsupportedOperationException("Не реализовано");
    }

    /**
     * Загружает пользователей с консоли.
     * @param length длина коллекции (1..10 000)
     * @return результат загрузки или {@code null} при отмене
     */
    @Override
    public LoadResult load(int length) {
        throw new UnsupportedOperationException("Не реализовано");
    }
}
