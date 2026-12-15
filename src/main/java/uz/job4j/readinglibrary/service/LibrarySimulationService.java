package uz.job4j.readinglibrary.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import uz.job4j.readinglibrary.domain.Library;
import uz.job4j.readinglibrary.domain.LibraryStatus;
import uz.job4j.readinglibrary.domain.Student;

/**
 * Запуск симуляции библиотеки и получение её состояния.
 *
 * <p>Поля {@code library} и {@code students} читаются и пишутся только под монитором сервиса.
 * Порядок захвата мониторов всегда «сервис → библиотека»; студенты берут только монитор библиотеки,
 * поэтому взаимной блокировки нет.
 */
@Service
public class LibrarySimulationService {

    private Library library;

    private List<Thread> students = List.of();

    /**
     * Запускает симуляцию. Проверка и запуск — под одним монитором,
     * чтобы два одновременных запроса не запустили две симуляции.
     *
     * @param n количество книг, не меньше 1
     * @param m количество студентов, не меньше 1
     * @param k время чтения одной книги в секундах, не меньше 0
     * @throws IllegalArgumentException          если параметры вне допустимых значений
     * @throws SimulationAlreadyStartedException если симуляция уже запускалась
     */
    public synchronized void start(int n, int m, int k) {
        if (n < 1 || m < 1 || k < 0) {
            throw new IllegalArgumentException(
                    "Недопустимые параметры: требуется n ≥ 1, m ≥ 1, k ≥ 0; получено n=%d, m=%d, k=%d"
                            .formatted(n, m, k));
        }
        if (library != null) {
            throw new SimulationAlreadyStartedException();
        }
        library = new Library(n);
        long readMillis = k * 1000L;
        int count = Math.min(n, m);
        List<Thread> threads = new ArrayList<>(count);
        for (int i = 1; i <= count; i++) {
            threads.add(new Thread(new Student(library, readMillis), "student-" + i));
        }
        students = List.copyOf(threads);
        for (Thread student : students) {
            student.start();
        }
    }

    /**
     * Состояние симуляции.
     *
     * @return {@code NOT_STARTED} до запуска; {@code FINISHED}, если свободных книг не осталось
     *         или все потоки завершились (например, прерваны); иначе {@code RUNNING}
     */
    public synchronized SimulationState state() {
        return snapshot().state();
    }

    /**
     * Счётчики библиотеки.
     *
     * @return снимок счётчиков; до запуска — нули
     */
    public synchronized LibraryStatus status() {
        return snapshot().status();
    }

    /**
     * Состояние и счётчики за один захват монитора: значения в ответе не противоречат друг другу.
     * Правила состояния — как в {@link #state()}.
     *
     * @return согласованный снимок симуляции
     */
    public synchronized SimulationSnapshot snapshot() {
        if (library == null) {
            return new SimulationSnapshot(SimulationState.NOT_STARTED, new LibraryStatus(0, 0, 0));
        }
        LibraryStatus status = library.status();
        SimulationState state = status.free() == 0 || students.stream().noneMatch(Thread::isAlive)
                ? SimulationState.FINISHED
                : SimulationState.RUNNING;
        return new SimulationSnapshot(state, status);
    }

    /**
     * Ждёт завершения всех потоков-студентов (для тестов).
     * Ожидание идёт вне монитора сервиса, чтобы не блокировать {@link #state()} и {@link #status()}.
     *
     * @throws InterruptedException если ожидающий поток прерван
     */
    public void awaitFinish() throws InterruptedException {
        List<Thread> threads;
        synchronized (this) {
            threads = students;
        }
        for (Thread student : threads) {
            student.join();
        }
    }
}
