package SIS5.SIS5.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorExceptionHandler> handleNotFound(Exception notFound) {
        ErrorExceptionHandler err = new ErrorExceptionHandler
                (
                LocalDateTime.now(),
                HttpStatus.NOT_FOUND.value(),
                notFound.getMessage()
        );
        return new ResponseEntity<>(err,HttpStatus.NOT_FOUND);
    }

    public ResponseEntity<ErrorExceptionHandler> handleBadRequest(Exception badRequest) {
        ErrorExceptionHandler err = new ErrorExceptionHandler
                (
                        LocalDateTime.now(),
                        HttpStatus.BAD_REQUEST.value(),
                        badRequest.getMessage()
                );
        return new ResponseEntity<>(err,HttpStatus.BAD_REQUEST);
    }
}
