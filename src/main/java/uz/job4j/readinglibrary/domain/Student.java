package uz.job4j.readinglibrary.domain;

import java.util.Optional;

/**
 * Студент: в своём потоке берёт свободную книгу, читает её и берёт следующую, пока свободные книги не закончатся.
 *
 * <p>Чтение ({@link Thread#sleep(long)}) идёт вне монитора библиотеки,
 * поэтому не мешает другим студентам брать книги и не блокирует статистику.
 */
public class Student implements Runnable {

    private final Library library;
    private final long readMillis;

    /**
     * @param library    библиотека
     * @param readMillis время чтения одной книги, мс
     */
    public Student(Library library, long readMillis) {
        this.library = library;
        this.readMillis = readMillis;
    }

    /**
     * Читает книги, пока они есть. При прерывании возвращает недочитанную книгу,
     * восстанавливает флаг прерывания и завершает работу.
     */
    @Override
    public void run() {
        Optional<Book> book = library.take();
        while (book.isPresent()) {
            Book current = book.get();
            try {
                Thread.sleep(readMillis);
            } catch (InterruptedException e) {
                library.giveBack(current);
                Thread.currentThread().interrupt();
                return;
            }
            library.finish(current);
            book = library.take();
        }
    }
}
