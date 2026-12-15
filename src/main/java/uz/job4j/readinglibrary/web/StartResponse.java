package uz.job4j.readinglibrary.web;

/**
 * Ответ на запуск симуляции: принятые параметры.
 *
 * @param books       количество книг ({@code n})
 * @param students    количество студентов ({@code m})
 * @param readSeconds время чтения одной книги в секундах ({@code k})
 */
public record StartResponse(
        int books,
        int students,
        int readSeconds) {
}
