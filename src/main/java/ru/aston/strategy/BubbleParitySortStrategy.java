package ru.aston.strategy;

import ru.aston.model.User;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/// Стратегия пузырьковой сортировки (устойчивая).

public class BubbleParitySortStrategy implements SortStrategy {
    private static final String CODE_NAME = "BUBBLE_PARITY";
    private static final String DISPLAY_NAME = "Сортировка пузырьком для четных значений";

    @Override
    public void sort(List<User> users, Comparator<User> comparator) {
        List<Integer> evenIndexes = new ArrayList<>();
        for (int i = 0; i < users.size(); i++) {
            if (users.get(i).getAge() % 2 == 0) {
                evenIndexes.add(i);
            }
        }

        for (int i = 0; i < evenIndexes.size(); i++) {
            for (int j = 0; j < evenIndexes.size() - i - 1; j++) {
                if (comparator.compare(users.get(evenIndexes.get(j)), users.get(evenIndexes.get(j + 1))) > 0) {
                    User change = users.get(evenIndexes.get(j + 1));
                    users.set(evenIndexes.get(j + 1), users.get(evenIndexes.get(j)));
                    users.set(evenIndexes.get(j), change);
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
