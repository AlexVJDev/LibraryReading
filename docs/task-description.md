# Многопоточная библиотека / Multithreaded Library

- [Русский](#задача-многопоточная-библиотека)
- [English](#task-multithreaded-library)

---

## Задача: многопоточная библиотека

Необходимо реализовать REST-сервис, имитирующий работу библиотеки.
В библиотеке находятся `N` книг, которые одновременно читают `M` студентов.
Чтение одной книги занимает `K` секунд.

Каждый студент берёт свободную книгу, читает её и переходит к следующей.
Прочитанная книга удаляется из библиотеки.

### REST API

| Эндпоинт                      | Назначение                                                               |
|-------------------------------|--------------------------------------------------------------------------|
| `/library/start?n=10&m=3&k=5` | Запустить симуляцию                                                      |
| `/library/status`             | Получить текущее количество свободных книг и книг, находящихся на чтении |

Параметры запуска:

| Параметр | Значение                          |
|----------|-----------------------------------|
| `n`      | `N` — количество книг             |
| `m`      | `M` — количество студентов        |
| `k`      | `K` — время чтения книги, секунды |

### Требования

- Каждый студент работает в отдельном потоке.
- Одну книгу может читать только один студент одновременно.
- Когда свободные книги заканчиваются, студенты завершают работу.
- Повторный запуск симуляции запрещён.
- Получение статистики должно быть потокобезопасным.

### Ограничения

- Все данные хранятся в оперативной памяти, без использования базы данных.
- Запрещено использовать классы из пакета `java.util.concurrent`.
- Для синхронизации необходимо использовать стандартные механизмы языка Java.

---

## Task: Multithreaded Library

Implement a REST service that simulates a library.
The library holds `N` books, which are read concurrently by `M` students.
Reading one book takes `K` seconds.

Each student takes a free book, reads it, and moves on to the next one.
A book that has been read is removed from the library.

### REST API (en)

| Endpoint                      | Purpose                                                   |
|-------------------------------|-----------------------------------------------------------|
| `/library/start?n=10&m=3&k=5` | Start the simulation                                      |
| `/library/status`             | Get the current number of free books and books being read |

Start parameters:

| Parameter | Meaning                            |
|-----------|------------------------------------|
| `n`       | `N` — number of books              |
| `m`       | `M` — number of students           |
| `k`       | `K` — time to read a book, seconds |

### Requirements

- Each student runs in a separate thread.
- A book can be read by only one student at a time.
- When there are no free books left, the students finish their work.
- Starting the simulation again is not allowed.
- Retrieving the statistics must be thread-safe.

### Constraints

- All data is stored in memory, without a database.
- Using classes from the `java.util.concurrent` package is prohibited.
- Synchronization must use the standard Java language mechanisms.
