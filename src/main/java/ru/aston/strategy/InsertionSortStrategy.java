package ru.aston.strategy;

import java.util.Comparator;
import java.util.List;
import ru.aston.model.User;

/// Стратегия сортировки вставками (устойчивая).

public class InsertionSortStrategy implements SortStrategy {

    @Override
    public void sort(List<User> users, Comparator<User> comparator) {
        throw new UnsupportedOperationException("Не реализовано");
    }

    @Override
    public String getCode() {
        throw new UnsupportedOperationException("Не реализовано");
    }

    @Override
    public String getDisplayName() {
        throw new UnsupportedOperationException("Не реализовано");
    }
}
