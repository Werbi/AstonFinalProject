package ru.aston.model;

import java.util.Objects;
import ru.aston.exception.ValidationException;
import ru.aston.validation.UserValidator;

/// Неизменяемый пользователь с тремя полями: возраст, имя и электронная почта.
public final class User {

    private final int age;
    private final String name;
    private final String email;

    private User(int age, String name, String email) {
        this.age = age;
        this.name = name;
        this.email = email;
    }

    public int getAge() {
        return age;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof User other)) {
            return false;
        }
        return age == other.age
            && name.equals(other.name)
            && email.equals(other.email);
    }

    @Override
    public int hashCode() {
        return Objects.hash(age, name, email);
    }

    @Override
    public String toString() {
        return "User{age=" + age + ", name='" + name + "', email='" + email + "'}";
    }

    /// Пошаговое создание валидного пользователя.
    public static final class Builder {

        private Integer age;
        private String name;
        private String email;

        /// Задаёт возраст.
        public Builder age(int age) {
            this.age = age;
            return this;
        }

        /// Задаёт имя.
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /// Задаёт электронную почту.
        public Builder email(String email) {
            this.email = email;
            return this;
        }

        /// Проверяет наличие и валидность всех полей и создаёт пользователя.
        public User build() {
            if (age == null) {
                throw new ValidationException("Не задан возраст пользователя");
            }
            if (name == null) {
                throw new ValidationException("Не задано имя пользователя");
            }
            if (email == null) {
                throw new ValidationException("Не задана электронная почта пользователя");
            }
            UserValidator.validateAge(age);
            String normalizedName = UserValidator.normalizeName(name);
            String normalizedEmail = UserValidator.normalizeEmail(email);
            return new User(age, normalizedName, normalizedEmail);
        }
    }
}
