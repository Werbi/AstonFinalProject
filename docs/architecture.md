# Архитектура

## Реализация источников данных (`ru.aston.datasource`)

- **`RandomUserDataSource`** — реализует интерфейс `UserDataSource` для типа `DataSourceType.RANDOM`. Поддерживает конструктор по умолчанию и конструктор с передачей `java.util.Random` для детерминированного тестирования.
- **`ManualUserDataSource`** — реализует интерфейс `UserDataSource` для типа `DataSourceType.MANUAL`. Принимает потоки ввода-вывода (`Scanner`, `PrintStream`) через конструктор и делегирует проверку и нормализацию полей классу `UserValidator`.
