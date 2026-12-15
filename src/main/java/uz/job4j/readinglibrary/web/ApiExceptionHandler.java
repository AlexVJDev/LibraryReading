package uz.job4j.readinglibrary.web;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import uz.job4j.readinglibrary.service.SimulationAlreadyStartedException;

/**
 * Ошибки API в формате {@link ProblemDetail} (RFC 9457).
 *
 * <p>Наследуется от {@link ResponseEntityExceptionHandler}, чтобы стандартные ошибки Spring MVC
 * (нет параметра, параметр не число) тоже возвращались как {@code ProblemDetail} со статусом 400.
 */
@RestControllerAdvice
public class ApiExceptionHandler extends ResponseEntityExceptionHandler {

    /**
     * Повторный запуск симуляции.
     *
     * @param e исключение
     * @return {@code 409 Conflict}
     */
    @ExceptionHandler(SimulationAlreadyStartedException.class)
    public ProblemDetail handleAlreadyStarted(SimulationAlreadyStartedException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, e.getMessage());
    }

    /**
     * Недопустимые параметры запуска.
     *
     * @param e исключение
     * @return {@code 400 Bad Request}
     */
    @ExceptionHandler(IllegalArgumentException.class)
    public ProblemDetail handleIllegalArgument(IllegalArgumentException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, e.getMessage());
    }
}
