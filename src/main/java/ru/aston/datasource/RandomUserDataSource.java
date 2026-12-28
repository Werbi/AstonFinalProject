package ru.aston.datasource;

import ru.aston.exception.ValidationException;
import ru.aston.io.LoadResult;
import ru.aston.model.DataSourceType;
import ru.aston.model.User;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Random;

/**
 * Источник данных: генерация случайных валидных пользователей.
 */
public class RandomUserDataSource implements UserDataSource {
    public static final int MIN_LENGTH = 1;
    public static final int MAX_LENGTH = 10_000;

    private static final String[] NAMES = {
        "Алексей", "Анна", "Артур", "Дарья", "Дмитрий",
        "Екатерина", "Елена", "Иван", "Мария", "Максим",
        "Никита", "Ольга", "Павел", "София", "Сергей"
    };

    private static final String[] DOMAINS = {
        "example.com", "mail.ru", "yandex.ru", "gmail.com", "aston.ru"
    };

    private final Random random;

    /**
     * Создаёт источник со случайным генератором по умолчанию.
     */
    public RandomUserDataSource() {
        this(new Random());
    }

    /**
     * Создаёт источник с заданным генератором.
     */
    public RandomUserDataSource(Random random) {
        this.random = Objects.requireNonNull(random, "Генератор случайных чисел не может быть null");
    }

    @Override
    public DataSourceType getType() {
        return DataSourceType.RANDOM;
    }

    @Override
    public LoadResult load(int length) {
        if (length < MIN_LENGTH || length > MAX_LENGTH) {
            throw new ValidationException(
                "Длина коллекции должна быть в диапазоне от " + MIN_LENGTH + " до " + MAX_LENGTH
            );
        }

        List<User> users = new ArrayList<>(length);
        for (int i = 0; i < length; i++) {
            String name = NAMES[random.nextInt(NAMES.length)];
            int age = 18 + random.nextInt(63);
            String email = "user" + (i + 1) + "_" + random.nextInt(10_000) + "@" + DOMAINS[random.nextInt(DOMAINS.length)];

            User user = new User.Builder()
                .age(age)
                .name(name)
                .email(email)
                .build();
            users.add(user);
        }

        return new LoadResult(users, List.of());
    }
}
