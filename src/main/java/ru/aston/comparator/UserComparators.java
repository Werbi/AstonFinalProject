package ru.aston.comparator;

import java.util.Comparator;
import java.util.Objects;
import ru.aston.model.SortOrder;
import ru.aston.model.User;
import ru.aston.model.UserField;

/// Компаратор пользователя по выбранному полю и направлению сортировки.

public final class UserComparators {

    private UserComparators() {
        throw new UnsupportedOperationException("Утилитарный класс не предназначен для создания экземпляров");
    }

    /**
     * Возвращает компаратор для указанного поля и направления.
     * @param field поле сортировки
     * @param order направление сортировки
     * @return компаратор пользователей
     */
    public static Comparator<User> forField(UserField field, SortOrder order) {
        Objects.requireNonNull(field, "Поле сортировки не задано");
        Objects.requireNonNull(order, "Направление сортировки не задано");
        Comparator<User> ascending = switch (field) {
            case AGE -> (first, second) -> Integer.compare(first.getAge(), second.getAge());
            case NAME -> (first, second) -> first.getName().compareToIgnoreCase(second.getName());
            case EMAIL -> (first, second) -> first.getEmail().compareToIgnoreCase(second.getEmail());
        };
        return order == SortOrder.DESC ? ascending.reversed() : ascending;
    }
}
