package ru.aston.strategy;

import java.util.Comparator;
import java.util.List;

import ru.aston.model.User;

/// Стратегия пузырьковой сортировки (устойчивая).

public class BubbleSortStrategy implements SortStrategy {
    private static final String CODE_NAME = "BUBBLE";
    private static final String DISPLAY_NAME = "Сортировка пузырьком";

    @Override
    public void sort(List<User> users, Comparator<User> comparator) {
        for (int i = 0; i < users.size(); i++) {
            for (int j = 0; j < users.size() - i - 1; j++) {
                if (comparator.compare(users.get(j), users.get(j + 1)) > 0) {
                    User change = users.get(j + 1);
                    users.set(j + 1, users.get(j));
                    users.set(j, change);
                }
            }
        }
    }

    @Override
    public String getCode() {
        return CODE_NAME;
    }

    @Override
    public String getDisplayName() {
        return DISPLAY_NAME;
    }
}
