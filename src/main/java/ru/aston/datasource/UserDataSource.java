package ru.aston.datasource;

import ru.aston.exception.DataLoadException;
import ru.aston.io.LoadResult;
import ru.aston.model.DataSourceType;

/// Общий контракт источников исходных данных.

public interface UserDataSource {

    /// @return тип источника для меню и сообщений
    DataSourceType getType();

    /// Загружает ровно {@code length} валидных пользователей.
    LoadResult load(int length);
}
