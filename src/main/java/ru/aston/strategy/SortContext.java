package ru.aston.strategy;

import java.util.Comparator;
import java.util.List;
import ru.aston.model.User;

/// Контекст паттерна «Стратегия».

public class SortContext {

    /// Создаёт контекст с начальной стратегией.
    public SortContext(SortStrategy strategy) {
        throw new UnsupportedOperationException("Не реализовано");
    }

    ///Заменяет текущую стратегию.
    public void setStrategy(SortStrategy strategy) {
        throw new UnsupportedOperationException("Не реализовано");
    }

    /// @return текущая стратегия
    public SortStrategy getStrategy() {
        throw new UnsupportedOperationException("Не реализовано");
    }

    /// Делегирует сортировку текущей стратегии.
    public void sort(List<User> users, Comparator<User> comparator) {
        throw new UnsupportedOperationException("Не реализовано");
    }
}
