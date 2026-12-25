package ru.aston.strategy;

import java.util.Comparator;
import java.util.List;
import ru.aston.model.User;

///Стратегия сортировки пользователей.

public interface SortStrategy {

    /// Сортирует коллекцию по переданному компаратору.
    void sort(List<User> users, Comparator<User> comparator);

    /// Короткий код стратегии для сообщений: BUBBLE, INSERTION и т. п.
    String getCode();

    /// @return русское название стратегии для меню
    String getDisplayName();
}
