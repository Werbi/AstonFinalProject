package ru.aston.model;

/// Поля пользователя, по которым поддерживается сортировка.
public enum UserField {
    AGE,
    NAME,
    EMAIL;

    /// Возвращает русское название поля для меню и сообщений.
    public String getDisplayName() {
        return switch (this) {
            case AGE -> "Возраст";
            case NAME -> "Имя";
            case EMAIL -> "Электронная почта";
        };
    }
}
