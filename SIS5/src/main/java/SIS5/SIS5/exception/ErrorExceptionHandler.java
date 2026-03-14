package SIS5.SIS5.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.springframework.web.bind.annotation.ControllerAdvice;

import java.time.LocalDateTime;

@AllArgsConstructor
@Getter
@Setter
public class ErrorExceptionHandler {
    private LocalDateTime timestamp;
    private Integer status;
    private String message;
}
