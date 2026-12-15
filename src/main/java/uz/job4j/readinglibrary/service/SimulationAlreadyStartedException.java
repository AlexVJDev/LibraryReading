package uz.job4j.readinglibrary.service;

/**
 * Повторный запуск симуляции: запрещён до перезапуска приложения.
 */
public class SimulationAlreadyStartedException extends RuntimeException {

    /**
     * Создаёт исключение со стандартным сообщением.
     */
    public SimulationAlreadyStartedException() {
        super("Симуляция уже запускалась; повторный запуск возможен только после перезапуска приложения");
    }
}
