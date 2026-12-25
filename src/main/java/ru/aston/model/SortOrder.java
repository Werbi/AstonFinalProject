package ru.aston.model;

///Направление сортировки.

public enum SortOrder {
    ASC,
    DESC;

    /// Возвращает русское название направления для меню и сообщений.
    public String getDisplayName() {
        return switch (this) {
            case ASC -> "по возрастанию";
            case DESC -> "по убыванию";
        };
    }
}
