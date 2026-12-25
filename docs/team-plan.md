# План команды, веток и слияния — только базовые требования

## 1. Состав команды, статус и распределение работы

| № | Участник | Ветка | Статус | Код | JUnit-тесты | Документация | Зависит от | Слияние в `master` |
| --- | --- | --- | --- | --- | --- | --- | --- | --- |
| 1 | Мелков Данил | `feature/01-model-comparators` | выполнен код, в `master` | `User` с Builder, `UserField`, `SortOrder`, `DataSourceType`, `UserComparators` | `UserTest`, `UserComparatorsTest` | `docs/requirements.md`: модель `User`, Builder (F-04) и компараторы (F-06); `docs/code-style.md` | — | 1 |
| 2 | Участник 2 | `feature/02-validation` | не выполнена | `UserValidator`, `ValidationException` | `UserValidatorTest` | `docs/requirements.md`: правила валидации и сообщения об ошибках (F-03) | 01 | 2 |
| 3 | Участник 3 | `feature/03-sorting-strategies` | не выполнена | `SortStrategy`, `SortContext`, пузырьковая сортировка, сортировка вставками; работа со стандартным `List<User>` | `SortContextTest`, `BubbleSortStrategyTest`, `InsertionSortStrategyTest` | `docs/architecture.md`: обзор архитектуры, пакеты, паттерн «Стратегия», правила сортировки | 01, 02 | 3 |
| 4 | Участник 4 | `feature/04-file-source` | не выполнена | `LoadResult` на `List<User>`, `UserFileReader` (Gson/JSON), `DataLoadException`, `UserDataSource`, `FileUserDataSource`, JSON-наборы данных | `UserFileReaderTest` | `data/input/README.md`; `docs/requirements.md`: файловый источник и формат JSON (F-02); `docs/architecture.md`: чтение файла и формат JSON | 01–03 | 4 |
| 5 | Участник 5 | `feature/05-data-sources` | не выполнена | `RandomUserDataSource`, `ManualUserDataSource`; генерация и ручной ввод с валидацией, проверка длины 1..10 000 | `DataSourcesTest` | `docs/requirements.md`: random, ручной ввод, длина коллекции (F-02, F-08); `docs/architecture.md`: random и ручной источники | 01–04 | 5 |
| 6 | Участник 6 | `feature/06-console-app` | не выполнена | `ConsoleApplication`: цикл, меню 0–4, обработка ошибок, загрузка/просмотр/сортировка | `ConsoleApplicationTest` | `README.md`: описание, сборка/запуск, меню 0–4, сценарии; `docs/architecture.md`: `ConsoleApplication` | 01–05 | 6 |
| 7 | Участник 7 | `feature/07-integration-release` | не выполнена | `app/Main` — тонкая точка входа; `ru.aston.app.Main` | ` ` | `docs/testing.md`: стратегия и 10 классов тестов; `README.md`: итоговый статус и ограничения; `docs/team-plan-basic.md`: статус веток и итоговые результаты; проверка конфигурации и ссылок | 01–06 | 7 |

Граф зависимостей:

```text
01 → 02 → 03 → 04 → 05 → 06 → 07
```

## 2. Общие правила для всех участников

## 3. Задачи по веткам

### Ветка 01 — `feature/01-model-comparators` (выполнен код, в `master` участником 1)



### Ветка 02 — `feature/02-validation`



### Ветка 03 — `feature/03-sorting-strategies`



### Ветка 04 — `feature/04-file-source`



### Ветка 05 — `feature/05-data-sources`



### Ветка 06 — `feature/06-console-app`



### Ветка 07 — `feature/07-integration-release`






