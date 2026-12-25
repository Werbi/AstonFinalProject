package ru.aston.strategy;

import java.util.Comparator;
import java.util.List;
import ru.aston.model.User;

/// Стратегия пузырьковой сортировки (устойчивая).

public class BubbleSortStrategy implements SortStrategy {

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
