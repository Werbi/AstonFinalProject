package ru.aston.strategy;

import java.util.Comparator;
import java.util.List;
import ru.aston.model.User;

/// Контекст паттерна «Стратегия».

public class SortContext  {
    private SortStrategy strategy;

    /// Создаёт контекст с начальной стратегией.
    public SortContext(SortStrategy strategy) {
        this.strategy = strategy;
    }

    ///Заменяет текущую стратегию.
    public void setStrategy(SortStrategy strategy) {
        this.strategy = strategy;
    }

    /// @return текущая стратегия
    public SortStrategy getStrategy() {
        return strategy;
    }

    /// Делегирует сортировку текущей стратегии.
    public void sort(List<User> users, Comparator<User> comparator) {
        strategy.sort(users, comparator);
    }
}
