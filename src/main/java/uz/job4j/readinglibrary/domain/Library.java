package uz.job4j.readinglibrary.domain;

import java.util.Deque;
import java.util.LinkedList;
import java.util.Optional;

/**
 * Потокобезопасное хранилище книг.
 *
 * <p>Всё изменяемое состояние ({@code free}, {@code reading}, {@code read}) читается и пишется
 * только под монитором этого объекта. Взятая книга удаляется из очереди свободных,
 * поэтому её не может взять другой студент.
 *
 * <p>Состояние заполняется в конструкторе; потокам-студентам объект передаётся через {@link Thread#start()}.
 */
public class Library {

    private final Deque<Book> free = new LinkedList<>();

    private int reading;
    private int read;

    /**
     * Создаёт библиотеку с книгами {@code 1..n}.
     * @param n количество книг
     */
    public Library(int n) {
        for (int i = 1; i <= n; i++) {
            free.addLast(new Book(i));
        }
    }

    /**
     * Выдаёт свободную книгу.
     * @return книга или {@link Optional#empty()}, если свободных книг не осталось
     */
    public synchronized Optional<Book> take() {
        Book book = free.pollFirst();
        if (book == null) {
            return Optional.empty();
        }
        reading++;
        return Optional.of(book);
    }

    /**
     * Отмечает книгу прочитанной: она удаляется из библиотеки.
     * @param book прочитанная книга
     */
    public synchronized void finish(Book book) {
        reading--;
        read++;
    }

    /**
     * Возвращает недочитанную книгу в начало очереди свободных (чтение прервано).
     * @param book недочитанная книга
     */
    public synchronized void giveBack(Book book) {
        reading--;
        free.addFirst(book);
    }

    /**
     * Снимок всех счётчиков за один захват монитора, чтобы значения относились к одному моменту.
     * @return текущее состояние библиотеки
     */
    public synchronized LibraryStatus status() {
        return new LibraryStatus(free.size(), reading, read);
    }
}
