package SIS4.SIS4.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public ResponseEntity<EventErrorResponse> handleNotFound(Exception notFound) {
        EventErrorResponse err = new EventErrorResponse(
                LocalDateTime.now(),
                HttpStatus.NOT_FOUND.value(),
                notFound.getMessage()
        );
        return new ResponseEntity<>(err,HttpStatus.NOT_FOUND);
    }
}
