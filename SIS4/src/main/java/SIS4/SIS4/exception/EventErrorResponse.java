package SIS4.SIS4.exception;


import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class    EventErrorResponse {
    private LocalDateTime timestamp;
    private int status;
    private String message;
}
