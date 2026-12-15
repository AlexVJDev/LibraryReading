package uz.job4j.readinglibrary.service;

import uz.job4j.readinglibrary.domain.LibraryStatus;

/**
 * Согласованный снимок симуляции: состояние и счётчики сняты за один захват монитора сервиса.
 *
 * @param state  состояние симуляции
 * @param status счётчики библиотеки
 */
public record SimulationSnapshot(SimulationState state, LibraryStatus status) {
}
