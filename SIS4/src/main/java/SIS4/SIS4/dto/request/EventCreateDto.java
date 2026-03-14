package SIS4.SIS4.dto.request;

import jakarta.validation.constraints.*;

public record EventCreateDto(

        @NotBlank(message = "Title must not be empty")
        @Size(min = 3, max = 50, message = "Title must be between 3 and 50 characters")
        String title,

        @NotBlank(message = "Email must not be empty")
        @Email(message = "Email must be valid")
        String email,

        @NotNull(message = "Ticket price must not be null")
        @Positive(message = "Ticket price must be positive")
        Double price,

        @Size(min = 3, max = 500, message = "Description must be between 3 and 500 characters")
        String description
) {}
