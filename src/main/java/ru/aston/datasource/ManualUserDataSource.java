package ru.aston.datasource;

import ru.aston.exception.DataLoadException;
import ru.aston.exception.ValidationException;
import ru.aston.io.LoadResult;
import ru.aston.model.DataSourceType;
import ru.aston.model.User;
import ru.aston.validation.UserValidator;

import java.io.PrintStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Scanner;

/**
 * Источник данных: ручной ввод пользователей с валидацией каждого поля.
 */
public class ManualUserDataSource implements UserDataSource {
    public static final int MIN_LENGTH = 1;
    public static final int MAX_LENGTH = 10_000;
    private static final String CANCEL_COMMAND = "exit";

    private final Scanner scanner;
    private final PrintStream out;

    /**
     * Создаёт источник ручного ввода.
     */
    public ManualUserDataSource(Scanner scanner, PrintStream out) {
        this.scanner = Objects.requireNonNull(scanner, "Scanner не может быть null");
        this.out = Objects.requireNonNull(out, "PrintStream не может быть null");
    }

    @Override
    public DataSourceType getType() {
        return DataSourceType.MANUAL;
    }

    /**
     * Загружает пользователей с консоли.
     *
     * @param length длина коллекции (1..10 000)
     * @return результат загрузки или {@code null} при отмене
     */
    @Override
    public LoadResult load(int length) {
        if (length < MIN_LENGTH || length > MAX_LENGTH) {
            throw new DataLoadException(
                "Длина коллекции должна быть в диапазоне от " + MIN_LENGTH + " до " + MAX_LENGTH
            );
        }

        out.println("Ручной ввод пользователей (" + length + " шт.). Для отмены введите '" + CANCEL_COMMAND + "'.");
        List<User> users = new ArrayList<>(length);

        for (int i = 0; i < length; i++) {
            out.println("--- Пользователь #" + (i + 1) + " ---");

            Integer age = readValidAge();
            if (age == null) {
                return null;
            }

            String name = readValidName();
            if (name == null) {
                return null;
            }

            String email = readValidEmail();
            if (email == null) {
                return null;
            }

            User user = new User.Builder()
                .age(age)
                .name(name)
                .email(email)
                .build();
            users.add(user);
        }

        return new LoadResult(users, List.of());
    }

    private Integer readValidAge() {
        while (true) {
            out.print("Введите возраст: ");
            if (!scanner.hasNextLine()) {
                return null;
            }
            String input = scanner.nextLine().trim();
            if (isCancel(input)) {
                return null;
            }
            try {
                return UserValidator.parseAge(input);
            } catch (ValidationException e) {
                out.println("Ошибка: " + e.getMessage());
            }
        }
    }

    private String readValidName() {
        while (true) {
            out.print("Введите имя: ");
            if (!scanner.hasNextLine()) {
                return null;
            }
            String input = scanner.nextLine();
            if (isCancel(input.trim())) {
                return null;
            }
            try {
                return UserValidator.normalizeName(input);
            } catch (ValidationException e) {
                out.println("Ошибка: " + e.getMessage());
            }
        }
    }

    private String readValidEmail() {
        while (true) {
            out.print("Введите email: ");
            if (!scanner.hasNextLine()) {
                return null;
            }
            String input = scanner.nextLine();
            if (isCancel(input.trim())) {
                return null;
            }
            try {
                return UserValidator.normalizeEmail(input);
            } catch (ValidationException e) {
                out.println("Ошибка: " + e.getMessage());
            }
        }
    }

    private boolean isCancel(String input) {
        return CANCEL_COMMAND.equalsIgnoreCase(input);
    }
}
