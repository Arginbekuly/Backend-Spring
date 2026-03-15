package com.example.social.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;

@AllArgsConstructor
@Getter
@Setter
public class ErrorExceptionHandler {
    private LocalDateTime timestamp;
    private Integer status;
    private String message;
}