package ru.aston.strategy;

import java.util.Comparator;
import java.util.List;

import ru.aston.model.User;

/// Стратегия сортировки вставками (устойчивая).

public class InsertionSortStrategy implements SortStrategy {

    private static final String CODE_NAME = "INSERTION";
    private static final String DISPLAY_NAME = "Сортировка вставками";

    @Override
    public void sort(List<User> users, Comparator<User> comparator) {
        for (int i = 1; i < users.size(); i++) {
            User key = users.get(i);

            int j = i - 1;
            while (j >= 0 && comparator.compare(users.get(j), key) > 0) {
                users.set(j + 1, users.get(j));
                j--;
            }
            users.set(j + 1, key);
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
