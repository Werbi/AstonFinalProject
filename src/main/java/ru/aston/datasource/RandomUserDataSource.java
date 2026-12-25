package ru.aston.datasource;

import java.util.Random;

import ru.aston.io.LoadResult;
import ru.aston.model.DataSourceType;

/// Источник данных: генерация случайных валидных пользователей.
public class RandomUserDataSource implements UserDataSource {

    /// Создаёт источник со случайным генератором по умолчанию.
    public RandomUserDataSource() {
        throw new UnsupportedOperationException("Не реализовано");
    }

    /// Создаёт источник с заданным генератором.
    public RandomUserDataSource(Random random) {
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
