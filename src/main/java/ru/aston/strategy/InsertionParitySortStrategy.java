package ru.aston.strategy;

import ru.aston.model.User;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/// Стратегия сортировки вставками (устойчивая).

public class InsertionParitySortStrategy implements SortStrategy {

    private static final String CODE_NAME = "INSERTION_PARITY";
    private static final String DISPLAY_NAME = "Сортировка вставками для четных значений";

    @Override
    public void sort(List<User> users, Comparator<User> comparator) {
        List<Integer> evenIndexes = new ArrayList<>();
        for (int i = 0; i < users.size(); i++) {
            if (users.get(i).getAge() % 2 == 0) {
                evenIndexes.add(i);
            }
        }

        for (int i = 1; i < evenIndexes.size(); i++) {
            User key = users.get(evenIndexes.get(i));

            int j = i - 1;
            while (j >= 0 && comparator.compare(users.get(evenIndexes.get(j)), key) > 0) {
                users.set(evenIndexes.get(j + 1), users.get(evenIndexes.get(j)));
                j--;
            }
            users.set(evenIndexes.get(j + 1), key);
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
