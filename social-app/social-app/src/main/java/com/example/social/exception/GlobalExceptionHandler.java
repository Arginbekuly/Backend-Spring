    package com.example.social.exception;
    import org.springframework.http.HttpStatus;
    import org.springframework.http.ResponseEntity;
    import org.springframework.web.bind.annotation.ExceptionHandler;
    import org.springframework.web.bind.annotation.RestControllerAdvice;

    import java.time.LocalDateTime;
    @RestControllerAdvice
    public class GlobalExceptionHandler {

        @ExceptionHandler(value = {PostNotFoundException.class})
        public ResponseEntity<ErrorExceptionHandler> handleNotFound(Exception ex) {
            ErrorExceptionHandler err = new ErrorExceptionHandler(
                    LocalDateTime.now(),
                    HttpStatus.NOT_FOUND.value(),
                    ex.getMessage()
            );
            return new ResponseEntity<>(err, HttpStatus.NOT_FOUND);
        }

        @ExceptionHandler(value = {IllegalArgumentException.class})
        public ResponseEntity<ErrorExceptionHandler> handleBadRequest(Exception ex) {
            ErrorExceptionHandler err = new ErrorExceptionHandler(
                    LocalDateTime.now(),
                    HttpStatus.BAD_REQUEST.value(),
                    ex.getMessage()
            );
            return new ResponseEntity<>(err, HttpStatus.BAD_REQUEST);
        }
    }