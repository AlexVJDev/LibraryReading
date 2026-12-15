package uz.job4j.readinglibrary.web;

import uz.job4j.readinglibrary.service.SimulationSnapshot;
import uz.job4j.readinglibrary.service.SimulationState;

/**
 * Ответ со статистикой симуляции.
 *
 * @param state   состояние симуляции
 * @param free    количество свободных книг
 * @param reading количество книг, которые сейчас читают
 * @param read    количество прочитанных книг
 */
public record StatusResponse(SimulationState state, int free, int reading, int read) {

    /**
     * Создаёт ответ из снимка сервиса.
     * @param snapshot согласованный снимок симуляции
     * @return ответ со статистикой
     */
    public static StatusResponse from(SimulationSnapshot snapshot) {
        return new StatusResponse(
                snapshot.state(),
                snapshot.status().free(),
                snapshot.status().reading(),
                snapshot.status().read());
    }
}
