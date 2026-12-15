package uz.job4j.readinglibrary.web;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import uz.job4j.readinglibrary.service.LibrarySimulationService;

/**
 * REST API симуляции библиотеки.
 */
@RestController
@RequestMapping("/library")
public class LibraryController {

    private final LibrarySimulationService service;

    /**
     * @param service сервис симуляции
     */
    public LibraryController(LibrarySimulationService service) {
        this.service = service;
    }

    /**
     * Запускает симуляцию; студенты читают в фоне.
     *
     * @param n количество книг
     * @param m количество студентов
     * @param k время чтения одной книги в секундах
     * @return {@code 202 Accepted} с принятыми параметрами
     */
    @GetMapping("/start")
    public ResponseEntity<StartResponse> start(@RequestParam int n, @RequestParam int m, @RequestParam int k) {
        service.start(n, m, k);
        return ResponseEntity.accepted().body(new StartResponse(n, m, k));
    }

    /**
     * Текущая статистика симуляции.
     * @return состояние и счётчики книг
     */
    @GetMapping("/status")
    public StatusResponse status() {
        return StatusResponse.from(service.snapshot());
    }
}
